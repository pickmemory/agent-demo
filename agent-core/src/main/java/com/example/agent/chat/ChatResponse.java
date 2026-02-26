package com.example.agent.chat;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * 对话响应
 */
@Data
@Builder
public class ChatResponse {
    private String conversationId;
    private String message;
    private List<String> sources;
}
