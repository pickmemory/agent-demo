package com.example.agent.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;
import java.util.Map;

/**
 * Agent 配置属性
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "agent")
public class AgentProperties {

    private PluginConfig plugin = new PluginConfig();
    private McpConfigSection mcp = new McpConfigSection();

    @Data
    public static class PluginConfig {
        private String pluginsDir = "./plugins";
        private SecurityConfig security = new SecurityConfig();
    }

    @Data
    public static class SecurityConfig {
        private boolean enabled = true;
        private boolean signatureVerification = true;
        private String publicKey;
    }

    @Data
    public static class McpConfigSection {
        private Duration timeout = Duration.ofSeconds(30);
        private List<String> protocols = List.of("http-sse", "stdio");
        private List<ServerConfig> servers;

        @Data
        public static class ServerConfig {
            private String id;
            private String protocol;
            private String endpoint;
            private Map<String, String> headers;
            private Duration timeout;
        }
    }
}
