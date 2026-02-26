package com.example.agent.api.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

/**
 * 统一错误响应
 */
@Data
@Builder
public class ErrorResponse {
    private int code;
    private String message;
    private String path;
    private Long timestamp;

    public static ErrorResponse of(int code, String message) {
        return ErrorResponse.builder()
            .code(code)
            .message(message)
            .path(ServletUriComponentsBuilder.fromCurrentRequest().build().getPath())
            .timestamp(System.currentTimeMillis())
            .build();
    }
}
