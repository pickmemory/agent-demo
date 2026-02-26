package com.example.agent.observability;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 可观测性自动配置
 */
@Configuration
@ComponentScan(basePackages = "com.example.agent.observability")
public class ObservabilityAutoConfiguration {
}
