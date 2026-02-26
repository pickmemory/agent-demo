package com.example.agent.api.exception;

/**
 * Skill 执行异常
 */
public class SkillExecutionException extends RuntimeException {
    public SkillExecutionException(String message) {
        super(message);
    }

    public SkillExecutionException(String message, Throwable cause) {
        super(message, cause);
    }
}
