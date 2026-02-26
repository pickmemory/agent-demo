package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 健康档案
 */
@Data
@Builder
public class HealthArchive {
    private String id;
    private String patientId;
    private String bloodType;
    private String allergies;
    private String chronicDiseases;
    private String medications;
    private Instant updatedAt;
}
