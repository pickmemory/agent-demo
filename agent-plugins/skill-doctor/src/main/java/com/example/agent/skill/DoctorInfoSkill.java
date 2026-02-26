package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 医生信息查询 Skill
 */
@Extension
public class DoctorInfoSkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "doctor-info";
    }

    @Override
    public String getDescription() {
        return "查询医生基本信息、职称、专长、所属科室";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String doctorId = (String) context.getParameters().get("doctorId");

        if (doctorId == null || doctorId.isEmpty()) {
            return SkillResult.error("缺少必填参数：doctorId");
        }

        try {
            // 模拟数据返回
            Object doctorInfo = java.util.Map.of(
                "id", doctorId,
                "name", "张医生",
                "title", "主任医师",
                "specialty", "心血管内科",
                "introduction", "从事心血管内科20年，擅长高血压、冠心病的诊治",
                "departmentId", "D001",
                "departmentName", "内科"
            );
            return SkillResult.success(doctorInfo);

        } catch (Exception e) {
            return SkillResult.error("查询异常：" + e.getMessage());
        }
    }

    @Override
    public List<SkillParameter> getParameters() {
        return List.of(
            SkillParameter.builder()
                .name("doctorId")
                .type("string")
                .required(true)
                .description("医生 ID")
                .build()
        );
    }

    @Override
    public int getTimeout() {
        return 10;
    }
}
