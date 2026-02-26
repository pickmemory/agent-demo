package com.example.agent.skill;

import org.pf4j.ExtensionPoint;

import java.util.List;

/**
 * Skill 基础接口 - 所有技能必须实现
 */
public interface Skill extends ExtensionPoint {

    /**
     * 技能唯一标识
     */
    String getName();

    /**
     * 技能描述 (用于 AI 理解)
     */
    String getDescription();

    /**
     * 执行技能
     * @param context 执行上下文
     * @return 执行结果
     */
    SkillResult execute(SkillContext context);

    /**
     * 获取参数定义
     */
    List<SkillParameter> getParameters();

    /**
     * 是否需要用户确认
     */
    default boolean requiresConfirmation() {
        return false;
    }

    /**
     * 超时时间 (秒)
     */
    default int getTimeout() {
        return 30;
    }
}
