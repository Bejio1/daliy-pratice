package tree;

import type.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t114
 * @Package tree
 * @Description:
 * @date 2026/6/9 17:02
 */

public class t114 {
    public void flatten(TreeNode root) {
        List<TreeNode> fr=new ArrayList<>();
        if(root==null){
            return;
        }
        Stack<TreeNode> stack=new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()){
            TreeNode treeNode=stack.pop();
            fr.add(treeNode);
            if(treeNode.right!=null)
                stack.push(treeNode.right);
            if(treeNode.left!=null)
                stack.push(treeNode.left);

        }
        TreeNode[] treeNodes=fr.toArray(TreeNode[]::new);
        for (int i = 0; i < treeNodes.length-1; i++) {
            treeNodes[i].left=null;
            treeNodes[i].right=treeNodes[i+1];
        }
        treeNodes[treeNodes.length-1].left=null;
        treeNodes[treeNodes.length-1].right=null;
    }

    TreeNode head;
    public void flatten1(TreeNode root) {
        if(root==null){
            return;
        }
        flatten1(root.right);
        flatten1(root.left);

        root.left=null;
        root.right=head;

        this.head=root;

    }
}