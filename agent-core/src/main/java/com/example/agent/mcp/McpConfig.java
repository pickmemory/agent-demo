package com.example.agent.mcp;

import lombok.Builder;
import lombok.Data;

import java.time.Duration;
import java.util.Map;

/**
 * MCP 配置
 */
@Data
@Builder
public class McpConfig {
    private String serverId;
    private String protocol;  // http-sse | stdio | websocket
    private String endpoint;
    private Map<String, String> headers;
    private Duration timeout;
    private Map<String, Object> extra;
}
