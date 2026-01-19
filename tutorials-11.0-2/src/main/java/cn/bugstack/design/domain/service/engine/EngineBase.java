package cn.bugstack.design.domain.service.engine;

import cn.bugstack.design.domain.model.aggregates.TreeRich;
import cn.bugstack.design.domain.model.vo.EngineResult;
import cn.bugstack.design.domain.model.vo.TreeNode;
import cn.bugstack.design.domain.model.vo.TreeRoot;
import cn.bugstack.design.domain.service.logic.LogicFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * @author 小傅哥，微信：fustack
 * @description
 * @date 2022/4/5
 * @github https://github.com/fuzhengwei/CodeDesignTutorials
 * @Copyright 公众号：bugstack虫洞栈 | 博客：https://bugstack.cn - 沉淀、分享、成长，让自己和他人都能有所收获！
 */
public abstract class EngineBase extends EngineConfig implements IEngine{

    private Logger logger = LoggerFactory.getLogger(EngineBase.class);

    @Override
    public abstract EngineResult process(Long treeId, String userId, TreeRich treeRich, Map<String, String> decisionMatter);

    // 核心决策方法（protected：子类可用，外部不可见）
    protected TreeNode engineDecisionMaker(TreeRich treeRich, Long treeId, String userId, Map<String, String> decisionMatter) {
        TreeRoot treeRoot = treeRich.getTreeRoot();
        Map<Long, TreeNode> treeNodeMap = treeRich.getTreeNodeMap();
        // 规则树根ID
        Long rootNodeId = treeRoot.getTreeRootNodeId();//找到这棵树的起始节点 ID，并从 Map 中取出对应的 TreeNode 对象。
        TreeNode treeNodeInfo = treeNodeMap.get(rootNodeId);

        //3 循环遍历决策树（直到遇到果实节点）  节点类型[NodeType]；1子叶、2果实  这里是如果是1就一直循环直到找到一个果实结果
        while (treeNodeInfo.getNodeType().equals(1)) {
            // 3.1 获取当前节点的规则Key
            String ruleKey = treeNodeInfo.getRuleKey();
            // 3.2 从配置中获取对应的规则处理器
            LogicFilter logicFilter = logicFilterMap.get(ruleKey);
            // 3.3 提取决策需要的具体值
            String matterValue = logicFilter.matterValue(treeId, userId, decisionMatter);
            // 3.4 执行规则判断，得到下一个节点
            Long nextNode = logicFilter.filter(matterValue, treeNodeInfo.getTreeNodeLinkList());
            // 3.5 移动到下一个节点
            treeNodeInfo = treeNodeMap.get(nextNode);
            // 3.6 记录决策日志
            logger.info("决策树引擎=>{} userId：{} treeId：{} treeNode：{} ruleKey：{} matterValue：{}", treeRoot.getTreeName(), userId, treeId, treeNodeInfo.getTreeNodeId(), ruleKey, matterValue);
        }
        return treeNodeInfo;
    }

}
