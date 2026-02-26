package com.example.agent.api.controller;

import com.example.agent.api.dto.ApiResponse;
import com.example.agent.api.dto.SkillInfo;
import com.example.agent.api.exception.SkillNotFoundException;
import com.example.agent.security.audit.Audited;
import com.example.agent.skill.Skill;
import com.example.agent.skill.SkillContext;
import com.example.agent.skill.SkillEngine;
import com.example.agent.skill.SkillRegistry;
import com.example.agent.skill.SkillResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Skill 管理控制器
 */
@RestController
@RequestMapping("/api/v1/skills")
@RequiredArgsConstructor
@Tag(name = "Skills", description = "技能管理接口")
public class SkillController {

    private final SkillRegistry skillRegistry;
    private final SkillEngine skillEngine;

    @GetMapping
    @Operation(summary = "获取所有 Skills", description = "列出所有可用的技能")
    public ApiResponse<List<SkillInfo>> listSkills() {
        List<SkillInfo> skills = skillRegistry.getAllSkills().stream()
            .map(this::toSkillInfo)
            .collect(Collectors.toList());
        return ApiResponse.success(skills);
    }

    @GetMapping("/{name}")
    @Operation(summary = "获取 Skill 详情", description = "根据名称获取技能详情")
    public ApiResponse<SkillInfo> getSkill(@PathVariable String name) {
        Skill skill = skillRegistry.getSkill(name);
        if (skill == null) {
            throw new SkillNotFoundException("Skill 不存在：" + name);
        }
        return ApiResponse.success(toSkillInfo(skill));
    }

    @PostMapping("/{name}/execute")
    @Operation(summary = "执行 Skill", description = "执行指定的技能")
    @Audited(action = "execute_skill", resource = "skill")
    public ApiResponse<Object> executeSkill(
            @PathVariable String name,
            @RequestBody(required = false) HashMap<String, Object> params) {

        SkillContext context = SkillContext.builder()
            .parameters(params != null ? params : new HashMap<>())
            .build();

        SkillResult result = skillEngine.execute(name, context);
        if (!result.isSuccess()) {
            return ApiResponse.error(3002, result.getErrorMessage());
        }
        return ApiResponse.success(result.getData());
    }

    private SkillInfo toSkillInfo(Skill skill) {
        List<SkillInfo.ParamInfo> params = skill.getParameters().stream()
            .map(p -> SkillInfo.ParamInfo.builder()
                .name(p.getName())
                .type(p.getType())
                .required(p.isRequired())
                .description(p.getDescription())
                .build())
            .collect(Collectors.toList());

        return SkillInfo.builder()
            .name(skill.getName())
            .description(skill.getDescription())
            .parameters(params)
            .requiresConfirmation(skill.requiresConfirmation())
            .timeout(skill.getTimeout())
            .build();
    }
}
