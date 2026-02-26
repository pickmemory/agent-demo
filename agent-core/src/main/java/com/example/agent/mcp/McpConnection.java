package com.example.agent.mcp;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * MCP 连接
 */
public interface McpConnection {

    String getId();

    McpStatus getStatus();

    List<McpTool> listTools();

    CompletableFuture<McpToolResult> callTool(McpToolCall call);

    void close();
}
