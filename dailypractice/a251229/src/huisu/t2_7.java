package huisu;

import type.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t2_7
 * @Package huisu
 * @Description: 2.7 回溯
 * 257. 二叉树的所有路径
 * 113. 路径总和 II
 * 1457. 二叉树中的伪回文路径
 * 1405 437. 路径总和 III
 * @date 2026/6/22 1:10
 */

public class t2_7 {

    //257
    List<String> res=new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        dfs(root,new StringBuilder());
        return res;
    }
    void dfs(TreeNode node,StringBuilder path){
        if(node==null){
            return;
        }
        int l=path.length();
        path.append(node.val);
        if(node.right!=null||node.left!=null){
            path.append("->");
        }
        int r=path.length();
        dfs(node.left,path);
        dfs(node.right,path);
        if(node.right==null&&node.left==null){
            res.add(new String(path));
        }
        path.delete(l,r);

    }

    //113
    List<List<Integer>> res1=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        dfs(root,targetSum,new ArrayList<>());
        return res1;
    }
    void dfs(TreeNode node,int target,List<Integer> ans){
        if(node==null){
            return;
        }
        ans.add(node.val);
        target-=node.val;
        dfs(node.left,target,ans);
        dfs(node.right,target,ans);
        if(node.left==null&&node.right==null&&target==0){
            res1.add(new ArrayList<>(ans));
        }
        ans.removeLast();
    }

    //1457

}