package com.example.agent.skill;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

/**
 * 安全上下文
 */
@Data
@Builder
public class SecurityContext {
    private String userId;
    private List<String> permissions;
    private String accessToken;
    private Instant expiresAt;
}
