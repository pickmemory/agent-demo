package com.example.agent.skill;

import org.pf4j.Extension;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 医院信息查询 Skill
 */
@Extension
public class HospitalInfoSkill implements Skill {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String getName() {
        return "hospital-info";
    }

    @Override
    public String getDescription() {
        return "查询医院基本信息、科室信息";
    }

    @Override
    public SkillResult execute(SkillContext context) {
        String hospitalId = (String) context.getParameters().get("hospitalId");

        if (hospitalId == null || hospitalId.isEmpty()) {
            return SkillResult.error("缺少必填参数：hospitalId");
        }

        try {
            // 模拟数据返回
            Object hospitalInfo = java.util.Map.of(
                "id", hospitalId,
                "name", "示例医院",
                "level", "三级甲等",
                "type", "综合",
                "address", "北京市朝阳区示例路1号",
                "phone", "010-12345678"
            );
            return SkillResult.success(hospitalInfo);

        } catch (Exception e) {
            return SkillResult.error("查询异常：" + e.getMessage());
        }
    }

    @Override
    public List<SkillParameter> getParameters() {
        return List.of(
            SkillParameter.builder()
                .name("hospitalId")
                .type("string")
                .required(true)
                .description("医院 ID")
                .build()
        );
    }

    @Override
    public int getTimeout() {
        return 10;
    }
}
