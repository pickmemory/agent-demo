package com.example.agent.observability.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Skill 指标收集器
 */
@Component
public class SkillMetrics {

    private final MeterRegistry meterRegistry;
    private final ConcurrentHashMap<String, AtomicInteger> activeSkills = new ConcurrentHashMap<>();

    public SkillMetrics(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    /**
     * 记录 Skill 调用
     */
    public void recordSkillCall(String skillName, boolean success, Duration duration) {
        // 调用计数
        Counter.builder("agent.skill.calls")
            .tag("skill", skillName)
            .tag("result", success ? "success" : "failure")
            .register(meterRegistry)
            .increment();

        // 执行时间
        Timer.builder("agent.skill.duration")
            .tag("skill", skillName)
            .register(meterRegistry)
            .record(duration);
    }

    /**
     * 开始执行 Skill
     */
    public void startSkill(String skillName) {
        AtomicInteger count = activeSkills.computeIfAbsent(skillName, k -> {
            AtomicInteger gauge = new AtomicInteger(0);
            Gauge.builder("agent.skill.active", gauge, AtomicInteger::get)
                .tag("skill", skillName)
                .register(meterRegistry);
            return gauge;
        });
        count.incrementAndGet();
    }

    /**
     * 结束执行 Skill
     */
    public void endSkill(String skillName) {
        AtomicInteger count = activeSkills.get(skillName);
        if (count != null) {
            count.decrementAndGet();
        }
    }

    /**
     * 记录 MCP 调用
     */
    public void recordMcpCall(String serverId, String toolName, boolean success, Duration duration) {
        Counter.builder("agent.mcp.calls")
            .tag("server", serverId)
            .tag("tool", toolName)
            .tag("result", success ? "success" : "failure")
            .register(meterRegistry)
            .increment();

        Timer.builder("agent.mcp.duration")
            .tag("server", serverId)
            .tag("tool", toolName)
            .register(meterRegistry)
            .record(duration);
    }

    /**
     * 记录对话请求
     */
    public void recordChatRequest(boolean stream, boolean success, Duration duration) {
        Counter.builder("agent.chat.requests")
            .tag("type", stream ? "stream" : "sync")
            .tag("result", success ? "success" : "failure")
            .register(meterRegistry)
            .increment();

        Timer.builder("agent.chat.duration")
            .tag("type", stream ? "stream" : "sync")
            .register(meterRegistry)
            .record(duration);
    }
}
