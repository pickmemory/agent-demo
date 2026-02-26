package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 健康档案查询 Skill
 */
@Extension
public class ArchivesQuerySkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "archives-query";
    }

    @Override
    public String getDescription() {
        return "查询个人健康档案";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String patientId = (String) context.getParameters().get("patientId");

        if (patientId == null || patientId.isEmpty()) {
            return SkillResult.error("缺少必填参数：patientId");
        }

        try {
            // 模拟数据返回
            Object archive = java.util.Map.of(
                "id", "A001",
                "patientId", patientId,
                "bloodType", "A",
                "allergies", "青霉素过敏",
                "chronicDiseases", "无",
                "medications", "无",
                "updatedAt", "2024-02-25T10:00:00Z"
            );
            return SkillResult.success(archive);

        } catch (Exception e) {
            return SkillResult.error("查询异常：" + e.getMessage());
        }
    }

    @Override
    public List<SkillParameter> getParameters() {
        return List.of(
            SkillParameter.builder()
                .name("patientId")
                .type("string")
                .required(true)
                .description("患者 ID")
                .build()
        );
    }

    @Override
    public int getTimeout() {
        return 10;
    }
}
