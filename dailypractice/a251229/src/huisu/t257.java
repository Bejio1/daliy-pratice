package huisu;

import type.TreeNode;
import tree.t105;

import java.util.ArrayList;
import java.util.List;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t257
 * @Package huisu
 * @Description: 二叉树的所有路径 给你一个二叉树的根节点 root ，按 任意顺序 ，返回所有从根节点到叶子节点的路径。  叶子节点 是指没有子节点的节点。
 * @date 2026/6/22 0:10
 */

public class t257 {


    public static void main(String[] args) {
        t105 ex=new t105();
        TreeNode treeNode= ex.buildTree(new int[]{1, 2, 5, 3}, new int[]{2, 5, 1, 3});
        t257 ex2=new t257();
        System.out.println(ex2.binaryTreePaths(treeNode));
    }
}