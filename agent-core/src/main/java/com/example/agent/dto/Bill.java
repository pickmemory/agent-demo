package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * 缴费信息
 */
@Data
@Builder
public class Bill {
    private String id;
    private String patientId;
    private String type;  // outpatient | inpatient
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal pendingAmount;
    private String status;  // paid | pending | partial
    private Instant createdAt;
    private Instant paidAt;
}
