package tree;

import type.TreeNode;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t124
 * @Package tree
 * @Description:
 * @date 2026/6/13 23:43
 */

public class t124 {
    int max=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return max;
    }
    int dfs(TreeNode node){
        if(node==null){
            return 0;
        }
        int l_max=dfs(node.left);
        int r_max=dfs(node.right);
        max=Math.max(max,l_max+r_max+node.val);
        return Math.max(Math.max(l_max,r_max)+node.val,0);
    }
}