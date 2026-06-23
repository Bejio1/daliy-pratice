package tree;

import type.TreeNode;

import java.util.*;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t965more
 * @Package tree
 * @Description: 课后作业： 965. 单值二叉树 https://leetcode.cn/problems/univalued-binary-tree/
 * 951. 翻转等价二叉树 https://leetcode.cn/problems/flip-equivalent-binary-trees/
 * 226. 翻转二叉树 https://leetcode.cn/problems/invert-binary-tree/
 * 617. 合并二叉树 https://leetcode.cn/problems/merge-two-binary-trees/
 * 2331. 计算布尔二叉树的值 https://leetcode.cn/problems/evaluate-boolean-binary-tree/
 * 508. 出现次数最多的子树元素和 https://leetcode.cn/problems/most-frequent-subtree-sum/
 * 1026. 节点与其祖先之间的最大差值 https://leetcode.cn/problems/maximum-difference-between-node-and-ancestor/
 * 1372. 二叉树中的最长交错路径 https://leetcode.cn/problems/longest-zigzag-path-in-a-binary-tree/
 * 1080. 根到叶路径上的不足节点 https://leetcode.cn/problems/insufficient-nodes-in-root-to-leaf-paths/
 * @date 2026/6/14 0:12
 */

public class t965more {
    //965
    int pre;
    public boolean isUnivalTree(TreeNode root) {
        pre=root.val;
        return dfs1(root);
    }
    private boolean dfs1(TreeNode node){
        if(node==null){
            return true;
        }
        if(pre!=node.val){
            return false;
        }
        return dfs1(node.right)&&dfs1(node.left);
    }
    //951
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        if (root1==null|| root2==null) {
            return root1==root2;
        }
        if (root1.val== root2.val) {
            return (flipEquiv(root1.left,root2.left)&&flipEquiv(root1.right,root2.right))
                    ||(flipEquiv(root1.left,root2.right)&&flipEquiv(root1.right,root2.left));
        }else {
            return false;
        }
    }
    //617
/*    public type.TreeNode mergeTrees(type.TreeNode root1, type.TreeNode root2) {
        merge(root1,root2);
        return root1;
    }
    void merge(type.TreeNode node1,type.TreeNode node2){
        if(node1==null&&node2==null){
            return ;
        }
        if(node1 == null){
            node1=new type.TreeNode(node2.val,node2.left,node2.right);
            merge(node1.left,node2.left);
            merge(node1.right,node2.right);
        }
        if(node2!=null){
            node1.val+= node2.val;
            merge(node1.left,node2.left);
            merge(node1.right,node2.right);
        }
    }*/
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) {
            return root2;
        }

        if (root2 == null) {
            return root1;
        }

        root1.val += root2.val;

        root1.left = mergeTrees(root1.left, root2.left);
        root1.right = mergeTrees(root1.right, root2.right);

        return root1;
    }
    //2331
    public boolean evaluateTree(TreeNode root) {

        if(root.left==null&&root.right==null){
            return root.val != 0;
        }

        boolean l=evaluateTree(root.left);
        boolean r=evaluateTree(root.right);

        if(root.val==2){
            return l||r;
        }
        if(root.val==3){
            return l&&r;
        }

        return false;
    }
    //508
    public int[] findFrequentTreeSum(TreeNode root) {
        Map<Integer,Integer> cnt=new HashMap<>();
        dfs2(root,cnt);
        List<Integer> res = new ArrayList<>();

        int max = Collections.max(cnt.values());
        for(Map.Entry<Integer, Integer> entry : cnt.entrySet()){
            if(entry.getValue() == max){
                res.add(entry.getKey());
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
    int dfs2(TreeNode node, Map<Integer,Integer> cnt){
        if(node==null) {
            return 0;
        }
        int sum=node.val+dfs2(node.left,cnt)+dfs2(node.right,cnt);
        cnt.put(sum,cnt.getOrDefault(sum,0)+1);
        return sum;
    }
    //1026
    int max;
    public int maxAncestorDiff(TreeNode root) {
        dfs3(root,root.val,root.val);
        return max;
    }
    public void dfs3(TreeNode node, int now_max, int now_min){
        if(node==null){
            return ;
        }
        max=Math.max(max,Math.max(Math.abs(node.val-now_max),Math.abs(node.val)-now_min));
        now_max=Math.max(now_max,node.val);
        now_min=Math.min(now_min, node.val);

        dfs3(node.left,now_max,now_min);
        dfs3(node.right,now_max,now_min);

    }
    //1372
    int max_len;
    public int longestZigZag(TreeNode root) {
        dfs4(root,0,0);
        return max_len;
    }
    public void dfs4(TreeNode node, int len, int dir){
        if(node==null){
            return;
        }
        if(max_len<len){
            max_len=len;
        }
        if(dir==0){
            dfs4(node.right,len+1,1);
            dfs4(node.left,1,0);
        }
        if(dir==1){
            dfs4(node.left,len+1,0);
            dfs4(node.right,1,1);
        }
    }
    //1080
    public TreeNode sufficientSubset(TreeNode root, int limit) {
        if(root == null){
            return null;
        }
        limit-=root.val;

        if(root.left == null && root.right == null){
            if(limit > 0){
                return null;
            }
            return root;
        }
        if(root.left!=null){
            root.left= sufficientSubset(root.left,limit);
        }
        if(root.right!=null){
            root.right= sufficientSubset(root.right,limit);
        }
        if(root.right==null&&root.left==null){
            return null;
        }
        return root;
    }




}