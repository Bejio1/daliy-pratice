package graph;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: hot100
 * @Package graph
 * @Description: 200, 994, 207, 208
 * @date 2026/6/22 1:38
 */

public class hot100 {
    //200
        /*    public int numIslands(char[][] grid) {
                int res=0;
                int n=grid.length;
                int m=grid[0].length;
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < m; j++) {
                        if(grid[i][j]=='1'){
                            dfs(grid,i,j);
                            res++;
                        }
                    }
                }
                return res;
            }
            void dfs(char[][] grid,int i,int j){
                if(i<0||i>=grid.length||j<0||j>=grid[0].length||grid[i][j]!='1'){
                    return;
                }
                grid[i][j]='2';
                dfs(grid,i,j-1);
                dfs(grid,i,j+1);
                dfs(grid,i-1,j);
                dfs(grid,i+1,j);
            }*/
    public int numIslands(char[][] grid) {
        int res=0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if(grid[i][j]=='1'){
                    bfs(grid,i,j);
                    res++;
                }
            }
        }
        return res;
    }
    void bfs(char[][] grid,int i,int j){
        Queue<int[]> queue=new ArrayDeque<>();
        queue.add(new int[]{i,j});
        while (!queue.isEmpty()){
            int[] temp=queue.remove();
            i=temp[0];
            j=temp[1];
            if(i>=0&&i<grid.length&&j>=0&&j<grid[i].length&&grid[i][j]=='1'){
                grid[i][j]='0';
                queue.add(new int[]{i, j + 1});
                queue.add(new int[]{i, j - 1});
                queue.add(new int[]{i+1, j});
                queue.add(new int[]{i-1, j});
            }
        }
    }

}