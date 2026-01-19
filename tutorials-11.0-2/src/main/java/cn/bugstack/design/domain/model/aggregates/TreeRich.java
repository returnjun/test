package cn.bugstack.design.domain.model.aggregates;

import cn.bugstack.design.domain.model.vo.TreeNode;
import cn.bugstack.design.domain.model.vo.TreeRoot;

import java.util.Map;

/**
 * 规则树聚合
 * 微信公众号：bugstack虫洞栈 | 专注原创技术专题案例
 * 论坛：http://bugstack.cn
 * Create by 小傅哥 on @2020
 */
public class TreeRich {//决策树聚合根

    private TreeRoot treeRoot;                          //树根信息
    private Map<Long, TreeNode> treeNodeMap;        //树节点ID -> 子节点

    public TreeRich(TreeRoot treeRoot, Map<Long, TreeNode> treeNodeMap) {
        this.treeRoot = treeRoot;
        this.treeNodeMap = treeNodeMap;
    }

    public TreeRoot getTreeRoot() {
        return treeRoot;
    }

    public void setTreeRoot(TreeRoot treeRoot) {
        this.treeRoot = treeRoot;
    }

    public Map<Long, TreeNode> getTreeNodeMap() {
        return treeNodeMap;
    }

    public void setTreeNodeMap(Map<Long, TreeNode> treeNodeMap) {
        this.treeNodeMap = treeNodeMap;
    }
}
// 核心作用：
// 1. 维护决策树的完整结构
// 2. 提供树节点的快速查找（通过nodeId）
// 3. 确保树的完整性（根节点必须存在）