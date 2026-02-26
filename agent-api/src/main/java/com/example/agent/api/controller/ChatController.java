package com.example.agent.api.controller;

import com.example.agent.api.dto.ApiResponse;
import com.example.agent.chat.ChatEngine;
import com.example.agent.chat.ChatRequest;
import com.example.agent.chat.ChatResponse;
import com.example.agent.security.audit.Audited;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

/**
 * 对话控制器
 */
@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
@Tag(name = "Chat", description = "对话接口")
public class ChatController {

    private final ChatEngine chatEngine;

    @PostMapping("/completions")
    @Operation(summary = "同步对话", description = "发送消息并获取同步响应")
    @Audited(action = "chat", resource = "conversation")
    public ApiResponse<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        ChatResponse response = chatEngine.chat(request);
        return ApiResponse.success(response);
    }

    @PostMapping(value = "/completions/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @Operation(summary = "流式对话", description = "发送消息并获取流式响应")
    @Audited(action = "chat_stream", resource = "conversation")
    public Flux<String> chatStream(@Valid @RequestBody ChatRequest request) {
        request.setStream(true);
        return chatEngine.chatStream(request);
    }
}
