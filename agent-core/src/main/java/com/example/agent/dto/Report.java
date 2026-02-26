package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 检验报告
 */
@Data
@Builder
public class Report {
    private String id;
    private String patientId;
    private String type;  // lab | imaging | pathology
    private String status;  // pending | completed
    private Object result;  // JSON 格式结果
    private Instant createdAt;
}
