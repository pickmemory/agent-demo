package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 缴费查询 Skill
 */
@Extension
public class BillQuerySkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "bill-query";
    }

    @Override
    public String getDescription() {
        return "查询患者门诊/住院费用明细";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String patientId = (String) context.getParameters().get("patientId");
        String type = (String) context.getParameters().getOrDefault("type", "all");

        if (patientId == null || patientId.isEmpty()) {
            return SkillResult.error("缺少必填参数：patientId");
        }

        try {
            // 模拟数据返回
            List<Object> bills = List.of(
                java.util.Map.of(
                    "id", "B001",
                    "patientId", patientId,
                    "type", "outpatient",
                    "totalAmount", "150.00",
                    "paidAmount", "150.00",
                    "pendingAmount", "0.00",
                    "status", "paid"
                ),
                java.util.Map.of(
                    "id", "B002",
                    "patientId", patientId,
                    "type", "inpatient",
                    "totalAmount", "5000.00",
                    "paidAmount", "3000.00",
                    "pendingAmount", "2000.00",
                    "status", "partial"
                )
            );
            return SkillResult.success(bills);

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
                .name("type")
                .type("string")
                .required(false)
                .description("费用类型：outpatient|inpatient|all")
                .defaultValue("all")
                .build()
        );
    }

    @Override
    public int getTimeout() {
        return 15;
    }
}
