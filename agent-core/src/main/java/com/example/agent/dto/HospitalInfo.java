package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * 医院信息
 */
@Data
@Builder
public class HospitalInfo {
    private String id;
    private String name;
    private String level;  // 三甲 | 三乙 | 二甲
    private String type;   // 综合 | 专科 | 中医
    private String address;
    private String phone;
    private List<Department> departments;
}
