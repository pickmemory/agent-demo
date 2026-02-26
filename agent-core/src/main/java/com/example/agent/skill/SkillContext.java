package com.example.agent.skill;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

/**
 * Skill 执行上下文
 */
@Data
@Builder
public class SkillContext {
    private String conversationId;
    private String userId;
    private Map<String, Object> parameters;
    private Map<String, Object> state;
    private SecurityContext security;
}
