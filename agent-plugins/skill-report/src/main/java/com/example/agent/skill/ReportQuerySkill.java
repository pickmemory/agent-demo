package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 检验检查报告查询 Skill
 */
@Extension
public class ReportQuerySkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "report-query";
    }

    @Override
    public String getDescription() {
        return "查询患者检验检查报告";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String patientId = (String) context.getParameters().get("patientId");
        String reportType = (String) context.getParameters().getOrDefault("reportType", "all");

        if (patientId == null || patientId.isEmpty()) {
            return SkillResult.error("缺少必填参数：patientId");
        }

        try {
            // 模拟数据返回
            List<Object> reports = List.of(
                java.util.Map.of(
                    "id", "R001",
                    "patientId", patientId,
                    "type", "lab",
                    "status", "completed",
                    "result", java.util.Map.of(
                        "items", List.of(
                            java.util.Map.of("name", "白细胞", "value", "6.5", "unit", "10^9/L", "range", "4-10"),
                            java.util.Map.of("name", "红细胞", "value", "4.8", "unit", "10^12/L", "range", "3.5-5.5")
                        )
                    ),
                    "createdAt", "2024-02-25T10:00:00Z"
                )
            );
            return SkillResult.success(reports);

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
                .build(),
            SkillParameter.builder()
                .name("reportType")
                .type("string")
                .required(false)
                .description("报告类型：lab|imaging|pathology|all")
                .defaultValue("all")
                .build()
        );
    }

    @Override
    public int getTimeout() {
        return 15;
    }
}
