package cn.bugstack.design.domain.service.engine;

import cn.bugstack.design.domain.service.logic.LogicFilter;
import cn.bugstack.design.domain.service.logic.impl.UserAgeFilter;
import cn.bugstack.design.domain.service.logic.impl.UserGenderFilter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author 小傅哥，微信：fustack
 * @description 引擎的基础配置类
 * @date 2022/4/5
 * @github https://github.com/fuzhengwei/CodeDesignTutorials
 * @Copyright 公众号：bugstack虫洞栈 | 博客：https://bugstack.cn - 沉淀、分享、成长，让自己和他人都能有所收获！
 */
public class EngineConfig {
    // 静态映射表：规则Key → 规则处理器
    static Map<String, LogicFilter> logicFilterMap;

    static {
        logicFilterMap = new ConcurrentHashMap<>();//线程安全版的高性能 Map，支持安全的高并发
        // 注册所有可用的规则处理器
        logicFilterMap.put("userAge", new UserAgeFilter());
        logicFilterMap.put("userGender", new UserGenderFilter());
        // 未来可以在这里轻松扩展
        // logicFilterMap.put("userIncome", new UserIncomeFilter());
        // logicFilterMap.put("userLocation", new UserLocationFilter());
    }

    public Map<String, LogicFilter> getLogicFilterMap() {
        return logicFilterMap;
    }

    public void setLogicFilterMap(Map<String, LogicFilter> logicFilterMap) {
        this.logicFilterMap = logicFilterMap;
    }

}
