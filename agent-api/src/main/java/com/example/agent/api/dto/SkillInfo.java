package com.example.agent.api.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * Skill 信息响应
 */
@Data
@Builder
public class SkillInfo {
    private String name;
    private String description;
    private List<ParamInfo> parameters;
    private boolean requiresConfirmation;
    private int timeout;

    @Data
    @Builder
    public static class ParamInfo {
        private String name;
        private String type;
        private boolean required;
        private String description;
    }
}
