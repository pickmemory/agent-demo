package com.example.agent.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * API Key 认证拦截器
 */
@Component
@Slf4j
public class AuthInterceptor implements HandlerInterceptor {

    @Value("${agent.security.enabled:true}")
    private boolean securityEnabled;

    @Value("${agent.security.api-key:}")
    private String validApiKey;

    private static final String API_KEY_HEADER = "X-API-Key";
    private static final String AUTHORIZATION_HEADER = "Authorization";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!securityEnabled) {
            log.debug("安全认证已禁用");
            return true;
        }

        // 放行健康检查和监控端点
        String path = request.getRequestURI();
        if (path.startsWith("/actuator/") ||
            path.startsWith("/api/v1/health") ||
            path.startsWith("/api/v1/docs") ||
            path.equals("/health")) {
            return true;
        }

        // 只对 /api/ 开头的路径进行认证
        if (!path.startsWith("/api/")) {
            return true;
        }

        // 检查 API Key
        String apiKey = request.getHeader(API_KEY_HEADER);
        if (apiKey == null) {
            String auth = request.getHeader(AUTHORIZATION_HEADER);
            if (auth != null && auth.startsWith("Bearer ")) {
                apiKey = auth.substring(7);
            }
        }

        if (apiKey == null || !apiKey.equals(validApiKey)) {
            log.warn("认证失败：无效的 API Key，路径：{}", path);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":2001,\"message\":\"认证失败，请提供有效的 API Key\"}");
            return false;
        }

        return true;
    }
}
