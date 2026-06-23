package lower_bound;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int lower_bound(int[] nums,int target ){
        int n=nums.length;
        int left=-1;
        int right=n;
        while (left+1<right){
            int mid=left+(right-left)/2;
            if(nums[mid]<target){
                left=mid;
            }else {
                right=mid;
            }
        }
        return right;
    }
    public int lower_bound1(int[] nums,double target ){
        int n=nums.length;
        int left=-1;
        int right=n;
        while (left+1<right){
            int mid=left+(right-left)/2;
            if(nums[mid]<target){
                left=mid;
            }else {
                right=mid;
            }
        }
        return right;
    }

    public int[] searchRange(int[] nums, int target) {
        int start=lower_bound(nums,target);
        if(start== nums.length||nums[start]!=target){
            return new int[] {-1,-1};
        }
        int end=lower_bound(nums,target+1)-1;
        return new int[]{start,end};
    }

    public int maximumCount(int[] nums) {
        int s=lower_bound(nums,0);
        int e=lower_bound(nums,1);
        int n=nums.length;

        return Math.max(s,n-e);
    }

    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        List<Integer> res=new ArrayList<>();
        int n=spells.length;
        int m=potions.length;
        Arrays.sort(potions);
        for (int i = 0; i < n; i++) {
            res.add((m-lower_bound1(potions,(double) success/spells[i])));
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] ints=new int[]{-3,-2,-1,0,0,1,2};
        Solution solution = new Solution();
        System.out.println(solution.maximumCount(ints));
    }

}