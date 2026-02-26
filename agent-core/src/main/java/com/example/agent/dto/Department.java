package com.example.agent.dto;

import lombok.Builder;
import lombok.Data;

/**
 * 科室信息
 */
@Data
@Builder
public class Department {
    private String id;
    private String name;
    private String description;
    private String location;
}
