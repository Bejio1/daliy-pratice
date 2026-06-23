package tree;

import type.TreeNode;

import java.util.*;


class Solution {

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> integers=new ArrayList<>();
        in(root,integers);
        return integers;
    }

    public void in(TreeNode treeNode, List<Integer> res){
        if (treeNode==null){
            return;
        }
        if (treeNode.left!=null){
            in(treeNode.left,res);
        }
        res.add(treeNode.val);
        if (treeNode.right!=null){
            in(treeNode.right,res);
        }
    }

    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int lmax=maxDepth(root.left);
        int rmax=maxDepth(root.right);
        return Math.max(lmax,rmax)+1;
    }
    public TreeNode invertTree(TreeNode root) {
        sw(root);
        return root;
    }
    public void sw(TreeNode root){
        if(root!=null){
            TreeNode treeNode=root.left;
            root.left=root.right;
            root.right=treeNode;
        }
        if(root!=null&&root.left!=null){
            sw(root.left);
        }
        if(root!=null&&root.right!=null){
            sw(root.right);
        }
    }

    public List<Integer> preorderTraversal(TreeNode root) {
/*        List<Integer> integers=new ArrayList<>();
        pr(root,integers);
        return integers;*/
        Stack<TreeNode> stack=new Stack<>();
        List<Integer> res=new ArrayList<>();
        if(root!=null)
            stack.push(root);
        while (!stack.isEmpty()){
            TreeNode temp=stack.pop();
            res.add(temp.val);
            if(temp.right!=null)
                stack.push(temp.right);
            if(temp.left!=null)
                stack.push(temp.left);
        }
        return res;
    }
    public List<Integer> pr(TreeNode p, List<Integer> list){
        if(p!=null){
            list.add(p.val);
            if(p.left!=null){
                pr(p.left,list);
            }
            if(p.right!=null){
                pr(p.right,list);
            }
        }
        return list;
    }
/*
    public boolean isSymmetric(type.TreeNode root) {
        //没有考虑空结点
        Stack<type.TreeNode> rl=new Stack<>();
        Stack<type.TreeNode> rr=new Stack<>();
        List<Integer> res_l=new ArrayList<>();
        List<Integer> res_r=new ArrayList<>();
        if(root!=null&&root.left!=null)
            rl.push(root.left);
        while (!rl.isEmpty()){
            type.TreeNode temp=rl.pop();
            res_l.add(temp.val);
            if(temp.right!=null)
                rl.push(temp.right);
            if(temp.left!=null)
                rl.push(temp.left);
        }
        if(root!=null&&root.right!=null)
            rr.push(root.right);
        while (!rr.isEmpty()){
            type.TreeNode temp=rr.pop();
            res_r.add(temp.val);
            if(temp.left!=null)
                rr.push(temp.left);
            if(temp.right!=null)
                rr.push(temp.right);
        }

        if(res_l.size()!=res_r.size()){
            return false;
        }
        boolean same=true;
        for (int i = 0; i < res_l.size(); i++) {
            if(res_l.get(i)!=res_r.get(i)){
                same=false;
                break;
            }
        }
        return same;
    }*/

    public boolean isSymmetric(TreeNode root) {
        if(root==null){
            return true;
        }
        return check(root.right,root.left);
    }
    public boolean check(TreeNode left, TreeNode right){
        if(right==null||left==null){
            return right==left;
        }
        return check(right.right,left.left)&&check(right.left,left.right)&&right.val==left.val;
    }

    private int diameter;

    public int diameterOfBinaryTree(TreeNode root) {
        depth(root);
        return diameter;
    }

    public int depth(TreeNode p){
        if(p==null){
            return 0;
        }

        int right=depth(p.right);
        int left=depth(p.left);

        diameter=Math.max(right+left,diameter);
        return Math.max(right,left)+1;
    }

/*    public int diameter (type.TreeNode p){
        if(p.left==null&&p.right==null){
            return 0;
        } else if (p.left!=null&&p.right==null) {
            return Math.max(diameter(p.left)+1,1);
        } else if (p.left==null&&p.right!=null) {
            return Math.max(diameter(p.right)+1,1);
        } else {
            return Math.max(diameter(p.right)+1,diameter(p.left)+1);
        }
    }*/

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res=new ArrayList<>();

        if(root==null){
            return res;
        }

        Queue<TreeNode> queue=new ArrayDeque<>();

        queue.offer(root);

        while (!queue.isEmpty()){
            List<Integer> integers=new ArrayList<>();
            //如果声明size会因为动态求size导致for循环终止条件一直变化
            int size=queue.size();
            for (int i = 0; i<size; i++) {
                TreeNode temp = queue.poll();
                integers.add(temp.val);
                if(temp.left!=null){
                    queue.offer(temp.left);
                }
                if(temp.right!=null){
                    queue.offer(temp.right);
                }
            }
            res.add(integers);
        }
        return res;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return BST(nums,0,nums.length);
    }

    public TreeNode BST(int[] nums, int left, int right){
        if(left==right){
            return null;
        }
        int m=(left+right)/2;
        return new TreeNode(nums[m],BST(nums,left,m),BST(nums,m+1,right));
    }

    public boolean isValidBST(TreeNode root) {
        List<Integer> integers=inorderTraversal(root);
        boolean va=true;
        for (int i = 1; i < integers.size(); i++) {
            if(integers.get(i)<=integers.get(i-1)){
                va=false;
                break;
            }
        }
        return va;
    }

    int now=0;

    public int kthSmallest(TreeNode root, int k) {
        return bst(root,k);
    }

    public int bst(TreeNode treeNode, int k){
        if(treeNode==null){
            return -1;
        }

        int left=bst(treeNode.left,k);

        if(left!=-1){
            return left;
        }

        now++;

        if(now==k){
            return treeNode.val;
        }

        return bst(treeNode.right,k);

/*        if(treeNode.left!=null&&now<k){
            return bst(treeNode.left,k);
        }
        if(now==k){
            return treeNode.val;
        }
        now++;
        return bst(treeNode.right,k);*/
    }

}