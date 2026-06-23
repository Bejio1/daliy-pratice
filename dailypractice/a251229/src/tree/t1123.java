package tree;

import type.TreeNode;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t1123
 * @Package tree
 * @Description:
 * @date 2026/6/13 23:48
 */

public class t1123 {
    int max_depth=-1;
    TreeNode ans;
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        dfs(root,0);
        return ans;
    }

    public int dfs(TreeNode node, int depth){
        if (node==null){
            max_depth= Math.max(max_depth,depth);
            return depth;
        }

        int ld=dfs(node.left,depth+1);

        int rd=dfs(node.right,depth+1);
        if (ld==rd&&ld==max_depth){
            ans=node;
        }
        return Math.max(ld,rd);
    }
}