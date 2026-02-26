package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 病历查询 Skill
 */
@Extension
public class RecordQuerySkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "record-query";
    }

    @Override
    public String getDescription() {
        return "查询患者电子病历";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String patientId = (String) context.getParameters().get("patientId");

        if (patientId == null || patientId.isEmpty()) {
            return SkillResult.error("缺少必填参数：patientId");
        }

        try {
            // 模拟数据返回
            List<Object> records = List.of(
                java.util.Map.of(
                    "id", "M001",
                    "patientId", patientId,
                    "department", "内科",
                    "doctor", "张医生",
                    "diagnosis", "上呼吸道感染",
                    "treatment", "口服抗生素，多饮水",
                    "visitTime", "2024-02-25T09:30:00Z"
                )
            );
            return SkillResult.success(records);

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
