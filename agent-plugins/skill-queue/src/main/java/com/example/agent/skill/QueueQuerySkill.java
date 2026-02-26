package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 排队叫号查询 Skill
 */
@Extension
public class QueueQuerySkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "queue-query";
    }

    @Override
    public String getDescription() {
        return "查询实时排队进度";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String patientId = (String) context.getParameters().get("patientId");

        if (patientId == null || patientId.isEmpty()) {
            return SkillResult.error("缺少必填参数：patientId");
        }

        try {
            // 模拟数据返回
            Object queueStatus = java.util.Map.of(
                "queueId", "Q001",
                "patientId", patientId,
                "department", "内科门诊",
                "currentNumber", 15,
                "waitingCount", 3,
                "estimatedWaitMinutes", 15,
                "status", "waiting",
                "createdAt", "2024-02-25T09:00:00Z"
            );
            return SkillResult.success(queueStatus);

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
        return 5;
    }
}
