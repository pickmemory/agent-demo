package com.example.agent.mcp;

import lombok.Builder;
import lombok.Data;

/**
 * MCP 工具定义
 */
@Data
@Builder
public class McpTool {
    private String name;
    private String description;
    private String inputSchema;  // JSON Schema
}
