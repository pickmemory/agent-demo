package com.example.agent.security.audit;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

/**
 * 审计日志
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {
    private String id;
    private String userId;
    private String action;
    private String resource;
    private String resourceId;
    private String ip;
    private String userAgent;
    private Map<String, Object> params;
    private String result;
    private String errorMessage;
    private Long duration;
    private Instant timestamp;
}
