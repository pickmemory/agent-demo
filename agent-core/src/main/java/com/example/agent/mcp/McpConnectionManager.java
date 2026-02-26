package com.example.agent.mcp;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

/**
 * MCP 连接管理器
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class McpConnectionManager {

    private final List<McpProvider> providers;
    private final Map<String, McpProvider> providerMap = new ConcurrentHashMap<>();
    private final Map<String, McpConnection> connections = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // 注册所有 Provider
        if (providers != null) {
            for (McpProvider provider : providers) {
                providerMap.put(provider.getProtocol(), provider);
                log.info("注册 MCP Provider: {}", provider.getProtocol());
            }
        }
        log.info("MCP 连接管理器初始化完成");
    }

    @PreDestroy
    public void destroy() {
        for (McpConnection connection : connections.values()) {
            try {
                connection.close();
            } catch (Exception e) {
                log.error("关闭 MCP 连接失败: {}", e.getMessage());
            }
        }
    }

    /**
     * 连接到 MCP 服务器
     */
    public McpConnection connect(McpConfig config) {
        McpProvider provider = providerMap.get(config.getProtocol());
        if (provider == null) {
            throw new IllegalArgumentException("不支持的协议: " + config.getProtocol());
        }

        McpConnection connection = provider.connect(config);
        connections.put(config.getServerId(), connection);
        log.info("已连接到 MCP 服务器: {}", config.getServerId());
        return connection;
    }

    /**
     * 获取连接
     */
    public McpConnection getConnection(String serverId) {
        return connections.get(serverId);
    }

    /**
     * 调用 MCP 工具
     */
    public CompletableFuture<McpToolResult> callTool(String serverId, McpToolCall call) {
        McpConnection connection = connections.get(serverId);
        if (connection == null) {
            return CompletableFuture.completedFuture(
                McpToolResult.builder()
                    .success(false)
                    .error("MCP 服务器未连接: " + serverId)
                    .build()
            );
        }
        return connection.callTool(call);
    }
}
