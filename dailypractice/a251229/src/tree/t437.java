package tree;

import type.TreeNode;

import java.util.*;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t437
 * @Package tree
 * @Description:
 * @date 2026/6/10 0:45
 */

public class t437 {
    /*public int pathSum(type.TreeNode root, int targetSum) {
        List<List<Integer>> all_path=new ArrayList<>();
        dfs(root,new ArrayList<>(),all_path);

        int[][] res=all_path.stream()
                .map(x -> x.stream()
                        .mapToInt(Integer::intValue)
                        .toArray())
                .toArray(int[][]::new);
        int cnt=0;
        for (int[] a:res){
            cnt+=sum(a,targetSum);
        }
        return cnt;

    }
    public int sum(int[] nums,int target){
        int n = nums.length;
        int[] s = new int[n + 1];

        for(int i=0;i<n;i++){
            s[i+1]=s[i]+nums[i];
        }

        Map<Integer,Integer> map=new HashMap<>();

        int ans=0;

        for(int sj:s){
            ans += map.getOrDefault(sj-target,0);
            map.merge(sj,1,Integer::sum);
        }

        return ans;
    }


    public void dfs(type.TreeNode treeNode,List<Integer> path,List<List<Integer>> res){
        if(treeNode==null){
            return ;
        }
        path.add(treeNode.val);
        if(treeNode.left==null&&treeNode.right==null){
            res.add(new ArrayList<>(path));
        }

        dfs(treeNode.left,path,res);
        dfs(treeNode.right,path,res);

        path.removeLast();
    }*/

    private int res;
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> cnt = new HashMap<>();
        cnt.put(0L, 1);
        bfs(root,0,targetSum,cnt);
        return res;
    }

    public void bfs(TreeNode node, long s, int targetSum, Map<Long, Integer> cnt){
        if(node==null){
            return;
        }
        s+=node.val;
        if(cnt.containsKey(s-targetSum)){
            res+=cnt.getOrDefault(s-targetSum,0);
        }
        cnt.merge(s,1,Integer::sum);
        bfs(node.left,s,targetSum,cnt);
        bfs(node.right,s,targetSum,cnt);
        cnt.merge(s,-1,Integer::sum);
    }

}
