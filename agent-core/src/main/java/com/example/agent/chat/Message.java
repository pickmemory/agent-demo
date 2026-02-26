package com.example.agent.chat;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 消息
 */
@Data
@Builder
public class Message {
    private String id;
    private String conversationId;
    private String role;  // user | assistant | system
    private String content;
    private Instant createdAt;
}
