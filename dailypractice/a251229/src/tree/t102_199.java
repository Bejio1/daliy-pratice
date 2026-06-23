package tree;

import type.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t102_199
 * @Package tree
 * @Description:
 * @date 2026/6/9 16:31
 */

public class t102_199 {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res=new ArrayList<>();
        if(root==null)
            return res;
        Queue<TreeNode> queue=new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()){
            int size=queue.size();
            List<Integer> integers=new ArrayList<>();
            while (size -->0){
                TreeNode temp=queue.poll();
                integers.add(temp.val);
                if(temp.left!=null){
                    queue.add(temp.left);
                }
                if(temp.right!=null){
                    queue.add(temp.right);
                }
            }
            res.add(integers);
        }
        return res;
    }
    public List<List<Integer>> levelOrder1(TreeNode root) {
        List<List<Integer>> res=new ArrayList<>();
        if(root==null)
            return res;
        List<TreeNode> cur=new ArrayList<>();
        cur.add(root);
        while (!cur.isEmpty()){
            List<Integer> integers=new ArrayList<>();
            List<TreeNode> nxt=new ArrayList<>();
            for (TreeNode temp:cur){
                integers.add(temp.val);
                if(temp.left!=null){
                    nxt.add(temp.left);
                }
                if(temp.right!=null){
                    nxt.add(temp.right);
                }
            }
            res.add(integers);
            cur=nxt;
        }
        return res;
    }


    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res=new ArrayList<>();
        if(root==null)
            return res;
        Queue<TreeNode> queue=new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()){
            int size=queue.size();
            while (size -->0){
                TreeNode temp=queue.poll();
                if(size==0){
                    res.add(temp.val);
                }
                if(temp.left!=null){
                    queue.add(temp.left);
                }
                if(temp.right!=null){
                    queue.add(temp.right);
                }
            }
        }
        return res;
    }


    public List<Integer> rightSideView1(TreeNode root) {
        List<Integer> res=new ArrayList<>();
        right(root,0,res);
        return res;
    }
    public void right(TreeNode node, int depth, List<Integer> integers){
        if(node==null){
            return;
        }
        if(integers.size()==depth){
            integers.add(node.val);
        }
        right(node.right,depth+1,integers);
        right(node.left,depth+1,integers);
    }
}