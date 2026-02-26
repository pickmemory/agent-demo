package com.example.agent.config;

import org.pf4j.spring.SpringPluginManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * PF4J 插件配置
 */
@Configuration
public class Pf4jConfig {

    @Bean
    public SpringPluginManager pluginManager(AgentProperties properties) {
        Path pluginsRoot = Paths.get(properties.getPlugin().getPluginsDir());
        return new SpringPluginManager(pluginsRoot);
    }
}
