package com.example.agent.skill;

import lombok.Builder;
import lombok.Data;

/**
 * Skill 参数定义
 */
@Data
@Builder
public class SkillParameter {
    private String name;
    private String type;  // string|number|boolean|array
    private boolean required;
    private String description;
    private Object defaultValue;
}
