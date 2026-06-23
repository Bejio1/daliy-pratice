package p2;

class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            while (nums[i]!=i+1&&nums[i]>0&&nums[i]<=n&&nums[nums[i] - 1] != nums[i]){
                int temp = nums[i] - 1;
                int temp2 = nums[temp];
                nums[temp] = nums[i];
                nums[i] = temp2;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // 所有学生都坐在正确的座位上
        return n + 1;
    }
}