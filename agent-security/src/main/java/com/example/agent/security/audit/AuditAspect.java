package com.example.agent.security.audit;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 审计日志切面
 */
@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class AuditAspect {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final ConcurrentLinkedQueue<AuditLog> auditLogs = new ConcurrentLinkedQueue<>();

    @Around("@annotation(audited)")
    public Object audit(ProceedingJoinPoint joinPoint, Audited audited) throws Throwable {
        long start = System.currentTimeMillis();
        String logId = UUID.randomUUID().toString();

        // 获取请求信息
        HttpServletRequest request = getCurrentRequest();
        String ip = request != null ? getClientIp(request) : "unknown";
        String userAgent = request != null ? request.getHeader("User-Agent") : "unknown";

        // 获取方法参数
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] paramNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();
        Map<String, Object> params = new java.util.HashMap<>();
        if (paramNames != null) {
            for (int i = 0; i < paramNames.length; i++) {
                params.put(paramNames[i], args[i]);
            }
        }

        AuditLog.AuditLogBuilder logBuilder = AuditLog.builder()
            .id(logId)
            .action(audited.action())
            .resource(audited.resource())
            .ip(ip)
            .userAgent(userAgent)
            .params(params)
            .timestamp(Instant.now());

        try {
            Object result = joinPoint.proceed();
            logBuilder.result("SUCCESS");
            return result;

        } catch (Throwable e) {
            logBuilder.result("FAILURE").errorMessage(e.getMessage());
            throw e;

        } finally {
            long duration = System.currentTimeMillis() - start;
            logBuilder.duration(duration);

            AuditLog auditLog = logBuilder.build();
            executor.submit(() -> {
                auditLogs.add(auditLog);
                log.info("Audit: {}", auditLog);
            });
        }
    }

    private HttpServletRequest getCurrentRequest() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attrs != null ? attrs.getRequest() : null;
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
