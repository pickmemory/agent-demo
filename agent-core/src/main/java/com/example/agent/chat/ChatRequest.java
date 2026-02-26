package com.example.agent.chat;

import lombok.Builder;
import lombok.Data;

/**
 * 对话请求
 */
@Data
@Builder
public class ChatRequest {
    private String conversationId;
    private String message;
    private boolean stream;
}
