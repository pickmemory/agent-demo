package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

/**
 * 医生信息
 */
@Data
@Builder
public class DoctorInfo {
    private String id;
    private String name;
    private String title;  // 主任医师 | 副主任医师 | 主治医师
    private String specialty;
    private String introduction;
    private String departmentId;
    private String departmentName;
}
