package com.example.agent.observability.metrics;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.boot.actuate.autoconfigure.metrics.MetricsProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 指标配置
 */
@Configuration
public class CustomMetricsConfig {

    @Bean
    public SkillMetrics skillMetrics(MeterRegistry meterRegistry) {
        return new SkillMetrics(meterRegistry);
    }
}
