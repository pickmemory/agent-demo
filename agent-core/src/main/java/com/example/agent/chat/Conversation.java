package com.example.agent.chat;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

/**
 * 对话
 */
@Data
@Builder
public class Conversation {
    private String id;
    private String userId;
    private String title;
    private List<Message> messages;
    private Instant createdAt;
    private Instant updatedAt;
}
