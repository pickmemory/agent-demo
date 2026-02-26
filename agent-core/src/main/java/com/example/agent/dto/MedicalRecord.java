package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 病历信息
 */
@Data
@Builder
public class MedicalRecord {
    private String id;
    private String patientId;
    private String department;
    private String doctor;
    private String diagnosis;
    private String treatment;
    private Instant visitTime;
}
