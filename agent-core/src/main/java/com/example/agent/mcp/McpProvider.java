package com.example.agent.mcp;

/**
 * MCP Provider 接口
 */
public interface McpProvider {

    String getProtocol();

    McpConnection connect(McpConfig config);

    void disconnect(McpConnection connection);
}
