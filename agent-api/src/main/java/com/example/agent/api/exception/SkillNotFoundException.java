package com.example.agent.api.exception;

/**
 * Skill 未找到异常
 */
public class SkillNotFoundException extends RuntimeException {
    public SkillNotFoundException(String message) {
        super(message);
    }
}
