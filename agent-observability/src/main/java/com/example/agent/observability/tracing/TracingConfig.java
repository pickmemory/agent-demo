package com.example.agent.observability.tracing;

import org.springframework.context.annotation.Configuration;

/**
 * 链路追踪配置 (简化版)
 * 实际生产环境可集成 Micrometer Tracing + Zipkin/Jaeger
 */
@Configuration
public class TracingConfig {

    // 可以通过 MDC 或 ThreadLocal 实现简单的追踪 ID 传递
    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    public static void setTraceId(String traceId) {
        TRACE_ID.set(traceId);
    }

    public static String getTraceId() {
        return TRACE_ID.get();
    }

    public static void clear() {
        TRACE_ID.remove();
    }
}
