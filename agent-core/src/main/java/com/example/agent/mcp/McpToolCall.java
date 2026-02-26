package com.example.agent.mcp;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

/**
 * MCP 工具调用请求
 */
@Data
@Builder
public class McpToolCall {
    private String toolName;
    private Map<String, Object> arguments;
    private String conversationId;
}
