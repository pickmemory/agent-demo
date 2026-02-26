package com.example.agent.chat;

import com.example.agent.skill.Skill;
import com.example.agent.skill.SkillContext;
import com.example.agent.skill.SkillEngine;
import com.example.agent.skill.SkillRegistry;
import com.example.agent.skill.SkillResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 对话引擎
 */
@Service
@Slf4j
public class ChatEngine {

    private final SkillRegistry skillRegistry;
    private final SkillEngine skillEngine;

    // ChatClient 是可选的
    @Autowired(required = false)
    private org.springframework.ai.chat.client.ChatClient.Builder chatClientBuilder;

    // 简单的内存存储，生产环境应使用数据库
    private final Map<String, Conversation> conversations = new ConcurrentHashMap<>();

    private static final String SYSTEM_PROMPT = """
        你是一个医疗咨询智能助手。你可以帮助患者：
        1. 查询医院和医生信息
        2. 查询检验检查报告
        3. 查询病历和健康档案
        4. 查询缴费情况和排队进度

        当需要查询具体信息时，请使用相应的工具函数。
        请用专业但友好的语气回答患者问题。
        """;

    public ChatEngine(SkillRegistry skillRegistry, SkillEngine skillEngine) {
        this.skillRegistry = skillRegistry;
        this.skillEngine = skillEngine;
    }

    /**
     * 发送消息并获取响应
     */
    public ChatResponse chat(ChatRequest request) {
        // 获取或创建会话
        Conversation conversation = getOrCreateConversation(request.getConversationId(), null);

        // 添加用户消息
        Message userMessage = Message.builder()
            .id(UUID.randomUUID().toString())
            .conversationId(conversation.getId())
            .role("user")
            .content(request.getMessage())
            .createdAt(Instant.now())
            .build();
        conversation.getMessages().add(userMessage);

        String responseContent;

        if (chatClientBuilder != null) {
            // 使用 AI 生成响应
            try {
                org.springframework.ai.chat.client.ChatClient chatClient = chatClientBuilder.build();
                List<org.springframework.ai.chat.messages.Message> messages = buildMessages(conversation);
                responseContent = chatClient.prompt(new org.springframework.ai.chat.prompt.Prompt(messages))
                    .call()
                    .content();
            } catch (Exception e) {
                log.error("AI 响应生成失败", e);
                responseContent = generateMockResponse(request.getMessage());
            }
        } else {
            // 无 AI 时的模拟响应
            responseContent = generateMockResponse(request.getMessage());
        }

        // 添加助手消息
        Message assistantMessage = Message.builder()
            .id(UUID.randomUUID().toString())
            .conversationId(conversation.getId())
            .role("assistant")
            .content(responseContent)
            .createdAt(Instant.now())
            .build();
        conversation.getMessages().add(assistantMessage);
        conversation.setUpdatedAt(Instant.now());

        return ChatResponse.builder()
            .conversationId(conversation.getId())
            .message(responseContent)
            .build();
    }

    /**
     * 流式响应
     */
    public Flux<String> chatStream(ChatRequest request) {
        ChatResponse response = chat(request);
        return Flux.just(response.getMessage());
    }

    /**
     * 生成模拟响应（无 AI 时使用）
     */
    private String generateMockResponse(String userMessage) {
        StringBuilder skillsInfo = new StringBuilder("我是医疗咨询智能助手。\n\n当前可用功能：\n");
        for (Skill skill : skillRegistry.getAllSkills()) {
            skillsInfo.append("- ").append(skill.getName()).append(": ").append(skill.getDescription()).append("\n");
        }
        skillsInfo.append("\n您可以通过以下 API 查询具体信息：\n");
        skillsInfo.append("- GET /api/v1/hospitals - 查询医院列表\n");
        skillsInfo.append("- GET /api/v1/doctors - 查询医生列表\n");
        skillsInfo.append("- GET /api/v1/patients/{id}/reports - 查询检验报告\n");
        skillsInfo.append("- GET /api/v1/patients/{id}/bills - 查询缴费情况\n");
        skillsInfo.append("- GET /api/v1/skills - 查看所有可用技能\n");
        return skillsInfo.toString();
    }

    /**
     * 获取或创建会话
     */
    public Conversation getOrCreateConversation(String conversationId, String userId) {
        if (conversationId != null && conversations.containsKey(conversationId)) {
            return conversations.get(conversationId);
        }

        Conversation conversation = Conversation.builder()
            .id(conversationId != null ? conversationId : UUID.randomUUID().toString())
            .userId(userId)
            .messages(new ArrayList<>())
            .createdAt(Instant.now())
            .updatedAt(Instant.now())
            .build();

        conversations.put(conversation.getId(), conversation);
        return conversation;
    }

    /**
     * 获取会话历史
     */
    public Conversation getConversation(String conversationId) {
        return conversations.get(conversationId);
    }

    /**
     * 构建消息列表
     */
    private List<org.springframework.ai.chat.messages.Message> buildMessages(Conversation conversation) {
        List<org.springframework.ai.chat.messages.Message> messages = new ArrayList<>();

        // 添加系统提示
        messages.add(new org.springframework.ai.chat.messages.SystemMessage(SYSTEM_PROMPT));

        // 添加可用 Skills 信息
        StringBuilder skillsInfo = new StringBuilder("可用工具：\n");
        for (Skill skill : skillRegistry.getAllSkills()) {
            skillsInfo.append("- ").append(skill.getName()).append(": ").append(skill.getDescription()).append("\n");
        }
        messages.add(new org.springframework.ai.chat.messages.SystemMessage(skillsInfo.toString()));

        // 添加历史消息
        for (Message msg : conversation.getMessages()) {
            switch (msg.getRole()) {
                case "user":
                    messages.add(new org.springframework.ai.chat.messages.UserMessage(msg.getContent()));
                    break;
                case "assistant":
                    messages.add(new org.springframework.ai.chat.messages.AssistantMessage(msg.getContent()));
                    break;
            }
        }

        return messages;
    }
}
