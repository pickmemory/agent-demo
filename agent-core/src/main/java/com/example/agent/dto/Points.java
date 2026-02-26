package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 积分信息
 */
@Data
@Builder
public class Points {
    private String userId;
    private Integer totalPoints;
    private Integer availablePoints;
    private Integer usedPoints;
    private Instant updatedAt;
}
