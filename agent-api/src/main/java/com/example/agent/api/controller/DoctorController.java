package com.example.agent.api.controller;

import com.example.agent.api.dto.ApiResponse;
import com.example.agent.dto.DoctorInfo;
import com.example.agent.security.audit.Audited;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 医生信息控制器
 */
@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
@Tag(name = "Doctor", description = "医生信息接口")
public class DoctorController {

    @GetMapping
    @Operation(summary = "医生列表", description = "获取医生列表")
    @Audited(action = "list_doctors", resource = "doctor")
    public ApiResponse<List<DoctorInfo>> listDoctors(
            @RequestParam(required = false) String departmentId,
            @RequestParam(required = false) String name) {
        // 模拟数据
        List<DoctorInfo> doctors = List.of(
            DoctorInfo.builder()
                .id("DR001")
                .name("张医生")
                .title("主任医师")
                .specialty("心血管内科")
                .introduction("从事心血管内科20年，擅长高血压、冠心病的诊治")
                .departmentId("D001")
                .departmentName("内科")
                .build(),
            DoctorInfo.builder()
                .id("DR002")
                .name("李医生")
                .title("副主任医师")
                .specialty("消化内科")
                .introduction("擅长消化系统疾病的诊治")
                .departmentId("D001")
                .departmentName("内科")
                .build()
        );
        return ApiResponse.success(doctors);
    }

    @GetMapping("/{id}")
    @Operation(summary = "医生详情", description = "获取医生详细信息")
    @Audited(action = "get_doctor", resource = "doctor")
    public ApiResponse<DoctorInfo> getDoctor(@PathVariable String id) {
        // 模拟数据
        DoctorInfo doctor = DoctorInfo.builder()
            .id(id)
            .name("张医生")
            .title("主任医师")
            .specialty("心血管内科")
            .introduction("从事心血管内科20年，擅长高血压、冠心病的诊治。曾在北京协和医院进修，发表SCI论文10余篇。")
            .departmentId("D001")
            .departmentName("内科")
            .build();
        return ApiResponse.success(doctor);
    }
}
