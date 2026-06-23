package tree;

import type.TreeNode;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t236
 * @Package tree
 * @Description:
 * @date 2026/6/13 3:38
 */

public class t236 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null||root==p||root==q){
            return root;
        }
        TreeNode left=lowestCommonAncestor(root.left,p,q);
        TreeNode right=lowestCommonAncestor(root.right,p,q);
        if(left!=null&&right!=null){
            return right;
        }
        if(left!=null){
            return lowestCommonAncestor(left,p,q);
        }
        return right;
    }
}