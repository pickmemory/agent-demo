package com.example.agent.api.controller;

import com.example.agent.api.dto.ApiResponse;
import com.example.agent.dto.*;
import com.example.agent.security.audit.Audited;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * 患者相关接口控制器
 */
@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Tag(name = "Patient", description = "患者相关接口")
public class PatientController {

    @GetMapping("/{id}/bills")
    @Operation(summary = "查询缴费情况", description = "查询患者的门诊/住院费用明细")
    @Audited(action = "query_bills", resource = "patient")
    public ApiResponse<List<Bill>> getBills(@PathVariable String id) {
        // 模拟数据
        List<Bill> bills = List.of(
            Bill.builder()
                .id("B001")
                .patientId(id)
                .type("outpatient")
                .totalAmount(new BigDecimal("150.00"))
                .paidAmount(new BigDecimal("150.00"))
                .pendingAmount(BigDecimal.ZERO)
                .status("paid")
                .createdAt(Instant.now().minusSeconds(86400))
                .paidAt(Instant.now())
                .build()
        );
        return ApiResponse.success(bills);
    }

    @GetMapping("/{id}/reports")
    @Operation(summary = "查询检验检查报告", description = "查询患者的检验报告、检查报告")
    @Audited(action = "query_reports", resource = "patient")
    public ApiResponse<List<Report>> getReports(
            @PathVariable String id,
            @RequestParam(required = false) String type) {
        // 模拟数据
        List<Report> reports = List.of(
            Report.builder()
                .id("R001")
                .patientId(id)
                .type("lab")
                .status("completed")
                .result("{\"items\":[{\"name\":\"白细胞\",\"value\":\"6.5\",\"unit\":\"10^9/L\",\"range\":\"4-10\"}]}")
                .createdAt(Instant.now().minusSeconds(3600))
                .build()
        );
        return ApiResponse.success(reports);
    }

    @GetMapping("/{id}/records")
    @Operation(summary = "查询病历", description = "查看患者的电子病历")
    @Audited(action = "query_records", resource = "patient")
    public ApiResponse<List<MedicalRecord>> getRecords(@PathVariable String id) {
        // 模拟数据
        List<MedicalRecord> records = List.of(
            MedicalRecord.builder()
                .id("M001")
                .patientId(id)
                .department("内科")
                .doctor("张医生")
                .diagnosis("上呼吸道感染")
                .treatment("口服抗生素，多饮水")
                .visitTime(Instant.now().minusSeconds(86400))
                .build()
        );
        return ApiResponse.success(records);
    }

    @GetMapping("/{id}/points")
    @Operation(summary = "查询积分", description = "查询用户的积分情况")
    @Audited(action = "query_points", resource = "patient")
    public ApiResponse<Points> getPoints(@PathVariable String id) {
        // 模拟数据
        Points points = Points.builder()
            .userId(id)
            .totalPoints(1000)
            .availablePoints(800)
            .usedPoints(200)
            .updatedAt(Instant.now())
            .build();
        return ApiResponse.success(points);
    }

    @GetMapping("/{id}/files")
    @Operation(summary = "查询健康档案", description = "查看个人健康档案")
    @Audited(action = "query_archives", resource = "patient")
    public ApiResponse<HealthArchive> getFiles(@PathVariable String id) {
        // 模拟数据
        HealthArchive archive = HealthArchive.builder()
            .id("A001")
            .patientId(id)
            .bloodType("A")
            .allergies("青霉素过敏")
            .chronicDiseases("无")
            .medications("无")
            .updatedAt(Instant.now())
            .build();
        return ApiResponse.success(archive);
    }

    @GetMapping("/{id}/queue")
    @Operation(summary = "查询排队叫号", description = "查看实时排队进度")
    @Audited(action = "query_queue", resource = "patient")
    public ApiResponse<QueueStatus> getQueue(@PathVariable String id) {
        // 模拟数据
        QueueStatus status = QueueStatus.builder()
            .queueId("Q001")
            .patientId(id)
            .department("内科门诊")
            .currentNumber(15)
            .waitingCount(3)
            .estimatedWaitMinutes(15)
            .status("waiting")
            .createdAt(Instant.now().minusSeconds(1800))
            .build();
        return ApiResponse.success(status);
    }
}
