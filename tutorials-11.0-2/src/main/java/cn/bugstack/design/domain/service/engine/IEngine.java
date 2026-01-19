package cn.bugstack.design.domain.service.engine;

import cn.bugstack.design.domain.model.aggregates.TreeRich;
import cn.bugstack.design.domain.model.vo.EngineResult;

import java.util.Map;

public interface IEngine {

    // 核心方法：执行决策流程
    EngineResult process(
            final Long treeId,           // 哪个决策树
            final String userid,         // 哪个用户
            TreeRich treeRich,           // 决策树结构
            final Map<String, String> decisionMatter // 决策数据
    );
}
