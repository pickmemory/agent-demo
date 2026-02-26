package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 排队状态
 */
@Data
@Builder
public class QueueStatus {
    private String queueId;
    private String patientId;
    private String department;
    private Integer currentNumber;
    private Integer waitingCount;
    private Integer estimatedWaitMinutes;
    private String status;  // waiting | called | completed
    private Instant createdAt;
}
