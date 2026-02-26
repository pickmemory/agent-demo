package com.example.agent.skill;

import lombok.Builder;
import lombok.Data;

import java.time.Duration;
import java.util.Map;

/**
 * Skill 执行结果
 */
@Data
@Builder
public class SkillResult {
    private boolean success;
    private Object data;
    private String errorMessage;
    private Map<String, Object> metadata;
    private Duration executionTime;

    public static SkillResult success(Object data) {
        return SkillResult.builder()
            .success(true)
            .data(data)
            .build();
    }

    public static SkillResult error(String message) {
        return SkillResult.builder()
            .success(false)
            .errorMessage(message)
            .build();
    }
}
