package com.example.agent.mcp;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

/**
 * MCP 工具调用结果
 */
@Data
@Builder
public class McpToolResult {
    private boolean success;
    private String content;
    private String error;
    private Map<String, Object> metadata;
}
