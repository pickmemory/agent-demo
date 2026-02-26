package com.example.agent.skill;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.pf4j.PluginManager;
import org.pf4j.PluginWrapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Skill 注册中心
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class SkillRegistry {

    private final PluginManager pluginManager;
    private final PluginSignatureVerifier pluginSignatureVerifier;

    private final Map<String, Skill> skills = new ConcurrentHashMap<>();

    /**
     * 初始化时加载所有 Skills
     */
    @PostConstruct
    public void init() {
        pluginManager.loadPlugins();
        pluginManager.startPlugins();

        for (PluginWrapper plugin : pluginManager.getPlugins()) {
            List<Skill> pluginSkills = pluginManager.getExtensions(Skill.class, plugin.getPluginId());
            for (Skill skill : pluginSkills) {
                if (pluginSignatureVerifier.verify(plugin)) {
                    skills.put(skill.getName(), skill);
                    log.info("注册 Skill: {}", skill.getName());
                } else {
                    log.warn("插件签名验证失败，跳过：{}", plugin.getPluginId());
                }
            }
        }
    }

    /**
     * 根据名称获取 Skill
     */
    public Skill getSkill(String name) {
        return skills.get(name);
    }

    /**
     * 获取所有可用的 Skills
     */
    public List<Skill> getAllSkills() {
        return new ArrayList<>(skills.values());
    }

    /**
     * 检查 Skill 是否存在
     */
    public boolean hasSkill(String name) {
        return skills.containsKey(name);
    }

    /**
     * 获取 Skill 数量
     */
    public int getSkillCount() {
        return skills.size();
    }
}
