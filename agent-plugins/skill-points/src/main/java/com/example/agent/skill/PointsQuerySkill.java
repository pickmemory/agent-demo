package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 积分管理 Skill
 */
@Extension
public class PointsQuerySkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "points-query";
    }

    @Override
    public String getDescription() {
        return "查询用户积分情况";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String userId = (String) context.getParameters().get("userId");

        if (userId == null || userId.isEmpty()) {
            return SkillResult.error("缺少必填参数：userId");
        }

        try {
            // 模拟数据返回
            Object points = java.util.Map.of(
                "userId", userId,
                "totalPoints", 1000,
                "availablePoints", 800,
                "usedPoints", 200,
                "updatedAt", "2024-02-25T10:00:00Z"
            );
            return SkillResult.success(points);

        } catch (Exception e) {
            return SkillResult.error("查询异常：" + e.getMessage());
        }
    }

    @Override
    public List<SkillParameter> getParameters() {
        return List.of(
            SkillParameter.builder()
                .name("userId")
                .type("string")
                .required(true)
                .description("用户 ID")
                .build()
        );
    }

    @Override
    public int getTimeout() {
        return 10;
    }
}
