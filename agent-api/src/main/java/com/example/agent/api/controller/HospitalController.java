package com.example.agent.api.controller;

import com.example.agent.api.dto.ApiResponse;
import com.example.agent.dto.Department;
import com.example.agent.dto.HospitalInfo;
import com.example.agent.security.audit.Audited;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 医院信息控制器
 */
@RestController
@RequestMapping("/api/v1/hospitals")
@RequiredArgsConstructor
@Tag(name = "Hospital", description = "医院信息接口")
public class HospitalController {

    @GetMapping
    @Operation(summary = "医院列表", description = "获取医院列表")
    @Audited(action = "list_hospitals", resource = "hospital")
    public ApiResponse<List<HospitalInfo>> listHospitals() {
        // 模拟数据
        List<HospitalInfo> hospitals = List.of(
            HospitalInfo.builder()
                .id("H001")
                .name("示例医院")
                .level("三级甲等")
                .type("综合")
                .address("北京市朝阳区示例路1号")
                .phone("010-12345678")
                .departments(List.of(
                    Department.builder().id("D001").name("内科").description("内科科室").location("1号楼").build(),
                    Department.builder().id("D002").name("外科").description("外科科室").location("2号楼").build()
                ))
                .build()
        );
        return ApiResponse.success(hospitals);
    }

    @GetMapping("/{id}")
    @Operation(summary = "医院详情", description = "获取医院详细信息")
    @Audited(action = "get_hospital", resource = "hospital")
    public ApiResponse<HospitalInfo> getHospital(@PathVariable String id) {
        // 模拟数据
        HospitalInfo hospital = HospitalInfo.builder()
            .id(id)
            .name("示例医院")
            .level("三级甲等")
            .type("综合")
            .address("北京市朝阳区示例路1号")
            .phone("010-12345678")
            .departments(List.of(
                Department.builder().id("D001").name("内科").description("内科科室").location("1号楼").build(),
                Department.builder().id("D002").name("外科").description("外科科室").location("2号楼").build(),
                Department.builder().id("D003").name("儿科").description("儿科科室").location("3号楼").build(),
                Department.builder().id("D004").name("妇产科").description("妇产科科室").location("3号楼").build()
            ))
            .build();
        return ApiResponse.success(hospital);
    }
}
