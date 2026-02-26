package com.example.agent.skill;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.timelimiter.TimeLimiter;
import io.github.resilience4j.timelimiter.TimeLimiterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

/**
 * Skill 执行引擎
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class SkillEngine {

    private final SkillRegistry skillRegistry;
    private final CircuitBreakerRegistry circuitBreakerRegistry;
    private final TimeLimiterRegistry timeLimiterRegistry;

    /**
     * 执行指定 Skill
     */
    public SkillResult execute(String skillName, SkillContext context) {
        Skill skill = skillRegistry.getSkill(skillName);
        if (skill == null) {
            return SkillResult.error("Skill 不存在：" + skillName);
        }

        // 验证参数
        SkillResult validationResult = validateParameters(skill, context);
        if (!validationResult.isSuccess()) {
            return validationResult;
        }

        Instant start = Instant.now();
        try {
            CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker(skillName);
            TimeLimiter timeLimiter = timeLimiterRegistry.timeLimiter(skillName);

            SkillResult result = circuitBreaker.executeSupplier(() -> {
                try {
                    return timeLimiter.executeFutureSupplier(() ->
                        CompletableFuture.supplyAsync(() -> skill.execute(context))
                    );
                } catch (Exception e) {
                    return SkillResult.error("执行超时：" + e.getMessage());
                }
            });

            result.setExecutionTime(Duration.between(start, Instant.now()));
            return result;

        } catch (Exception e) {
            log.error("Skill 执行异常：{} - {}", skillName, e.getMessage(), e);
            return SkillResult.builder()
                .success(false)
                .errorMessage("执行异常：" + e.getMessage())
                .executionTime(Duration.between(start, Instant.now()))
                .build();
        }
    }

    /**
     * 验证参数
     */
    private SkillResult validateParameters(Skill skill, SkillContext context) {
        for (SkillParameter param : skill.getParameters()) {
            if (param.isRequired()) {
                Object value = context.getParameters().get(param.getName());
                if (value == null) {
                    return SkillResult.error("缺少必填参数：" + param.getName());
                }
            }
        }
        return SkillResult.success(null);
    }
}
