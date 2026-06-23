package tree;

import type.TreeNode;

import java.util.Arrays;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t105
 * @Package tree
 * @Description:
 * @date 2026/6/9 20:52
 */

public class t105 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n=preorder.length;
        if(n==0){
            return null;
        }
        int left_size = 0;
        for (int i = 0; i < inorder.length; i++) {
            if(inorder[i]==preorder[0])
                left_size=i;
        }

        int[] pre1=Arrays.copyOfRange(preorder,1,left_size+1);
        int[] pre2=Arrays.copyOfRange(preorder,left_size+1,n);
        int[] in1=Arrays.copyOfRange(inorder, 0,left_size);
        int[] in2=Arrays.copyOfRange(inorder, left_size+1,n);

        TreeNode left = buildTree(pre1,in1);
        TreeNode right = buildTree(pre2,in2);

        return new TreeNode(preorder[0],left,right);
    }

    public static void main(String[] args) {
        int[] pre={3,9,20,15,7};
        int[] in={9,3,15,20,7};
        t105 t105=new t105();
        t105.buildTree(pre,in);

    }
}