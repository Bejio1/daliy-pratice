package p0;

import java.util.*;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2025, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: p0.Solution
 * @Package PACKAGE_NAME
 * @Description:
 * @date 2025/12/29 15:43
 */

class Solution {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hashmap = new HashMap<>(nums.length);
        hashmap.put(nums[0], 0);
        for (int i = 1; i < nums.length; i++) {
            if (hashmap.containsKey(target - nums[i])) {
                return new int[]{i, hashmap.get(target - nums[i])};
            } else {
                hashmap.put(nums[i], i);
            }

        }
        throw new IllegalArgumentException("can`t find");
//        for(int i=0;i<nums.length;i++){
//            for(int j=i+1;j<nums.length;j++){
//                if(nums[i]+nums[j]==target){
//                    return new int[]{i,j};
//                }
//            }
//        }
//        throw new RuntimeException("No two sum solution");
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        //我简直是神人。。。。。。
/*    public List<List<String>> groupAnagrams(String[] strs) {
        for (int i = 0; i < strs.length; i++) {
            Arrays.sort(strs[i].toCharArray());
        }
        List<List<String>> res;
        Map<String,Integer> hashmap=new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            if(hashmap.containsKey(strs[i])){

            }
            else {
                hashmap.put(strs[i],i);
            }
        }

        return
    }*/
        Map<String, List<String>> hashmap = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if (hashmap.containsKey(key)) {
                hashmap.get(key).add(strs[i]);
            } else {
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                hashmap.put(key, list);
            }
        }

        return new ArrayList<>(hashmap.values());
    }

    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int res = 1;
        int max = 1;
        for (int i = 0; i < nums.length - 1; i++) {

            if ((nums[i] + 1) == nums[i + 1]) {
                max++;
            } else if (nums[i] == nums[i + 1]) {
                continue;
            } else {
                max = 1;
            }
            if (res < max)
                res = max;

        }
        if (nums.length == 0) {
            res = 0;
        }
        return res;
    }

    public int vowelConsonantScore(String s) {
        int v = 0, c = 0;
        for (char t : s.toCharArray()) {
            if (t < ('a') || t > 'z')
                continue;
            if (t == 'a' || t == 'e' || t == 'i' || t == 'o' || t == 'u')
                v++;
            else
                c++;
        }

        if (c == 0)
            return 0;
        else
            return v / c;
    }

    public void moveZeroes(int[] nums) {
//        int len=nums.length;
//        int count=0;
//        int fz=0;
//        for (int i = 0; i < len-count; i++) {
//            if(nums[i]==0){
//                for (int j = i; j<len-1; j++) {
//                    if(nums[j+1]!=0) {
//                        nums[j] = nums[j + 1];
//                    }
//                    else{
//                        fz = j;
//                        nums[fz]=nums[j+1];
//                    }
//                    count++;
//                }
//                nums[len-count-1]=0;
//            }
//        }

        int len = nums.length;
        int count = 0;
        for (int i = 0; i < len - count; i++) {
            if (nums[i] == 0) {
                for (int j = i; j < len - count - 1; j++) {
                    nums[j] = nums[j + 1];
                }
                nums[len - count - 1] = 0;
                count++;
                i--;
            }
        }


    }

    public int maxArea(int[] height) {
/*
        int high=height.length;
        int low=0;
        int max=0;
        for (int i = 0; i < high; i++) {
            for (int j =high-1 ; j>low ; j--) {
                if(Math.min(height[i],height[j])*(j-i)>max)
                    max=Math.min(height[i],height[j])*(j-i);
            }
        }
        return max;
*/
        int left = 0;
        int right = height.length - 1;
        int max = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int area = h * (right - left);
            max = Math.max(max, area);

            // 移动短板
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max;
    }

    public List<List<Integer>> threeSum(int[] nums) {
//        List<List<Integer>> res=new ArrayList<>();不能去重
//        Set<List<Integer>> set =new HashSet<>();
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = 0; j < i; j++) {
//                for (int k = nums.length-1; k >i ; k--) {
//                    if(nums[i]+nums[j]+nums[k]==0) {
//                        List<Integer> temp=new ArrayList<>();
//                        temp.add(nums[i]);
//                        temp.add(nums[j]);
//                        temp.add(nums[k]);
//
//                        Collections.sort(temp);
//                        set.add(temp);
//                    }
//                }
//            }
//        }
//        return new ArrayList<>(set);
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    right--;
                    left++;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }

            }

        }
        return res;
    }

    public int trap(int[] height) {
        int res = 0;
        int right = height.length - 1;
        int left = 0;
        int rmax = 0, lmax = 0;
        while (left < right) {
            if (height[right] > height[left]) {
                if (height[left] > lmax) {
                    lmax = height[left];
                }
                res += lmax - height[left];
                left++;
            } else {
                if (height[right] > rmax) {
                    rmax = height[right];
                }
                res += rmax - height[right];
                right--;
            }
        }
        return res;
    }

    public int lengthOfLongestSubstring( String s) {
        int res = 0;
        Set<Character> characterSet = new HashSet<>();
        int left = 0;
        for (int i = 0; i < s.length(); i++) {
            char temp = s.charAt(i);
            while (characterSet.contains(temp)) {
                characterSet.remove(s.charAt(left));
                left++;
            }
            characterSet.add(temp);
            res = Math.max(characterSet.size(), res);


        }
        return res;
    }

    public List<Integer> findAnagrams(String s, String p) {
        int size = p.length();
        List<Integer> res = new ArrayList<>();
        char[] ns = s.toCharArray();
        char[] np = p.toCharArray();
        Arrays.sort(np);
        for (int i = 0; i < s.length() - size + 1; i++) {
            char[] temp = new char[size];
            System.arraycopy(ns, i, temp, 0, size);
            Arrays.sort(temp);
            if (Arrays.equals(np, temp)) {
                res.add(i);
            }
        }
        return res;
    }

    public int subarraySum(int[] nums, int k) {
/*        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            int right = i;
            int sum = 0;
            while (right < nums.length) {
                sum += nums[right];
                if (sum == k) {
                    res++;
                }
                right++;
            }
        }
        return res;*/
        int res = 0;
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);
        int pre = 0;
        for (int i = 0; i < nums.length; i++) {
            pre += nums[i];
            if (mp.containsKey(pre - k)) {
                res += mp.get(pre - k);
            }
            mp.put(pre, mp.getOrDefault(pre, 0) + 1);

        }
        return res;
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
/*        int[] res=new int[nums.length-k+1];
        for (int i = 0; i < nums.length-k+1; i++) {
            int max=nums[i];
            for (int j = i; j < i+k; j++) {
                if(max<nums[j]){
                    max=nums[j];
                }
            }
            res[i]=max;
        }
        return res;*/
/*        int n=nums.length;
        int[] res=new int[n-k+1];
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 0; i < n; i++) {
            pq.offer(nums[i]);
            if(i>=k-1){
                res[i-k+1]=pq.peek();
                pq.remove(nums[i-k+1]);
            }
        }
        return res;*/
        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offer(i);
            if (i >= k - 1) {
                res[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return res;
    }

    public String minWindow(String s, String t) {
        /*
        HashMap<Character,Integer> mp1=new HashMap<>();
        HashMap<Character,Integer> mp2=new HashMap<>();
        char[] t1=t.toCharArray();
        char[] s1=s.toCharArray();
        int m=s1.length;
        int n=t1.length;
        for(char i:t1){
            mp1.put(i,mp1.getOrDefault(i,0 )+1);
        }
        int right=0,left=0;
        while (!(mp2.entrySet().containsAll(mp1.entrySet()))&&right < m){
            mp2.put(s1[right],mp2.getOrDefault(s1[right],0)+1);
            right++;
        }
        while (mp2.entrySet().containsAll(mp1.entrySet())&&){
            mp2.remove(s1[left],mp2.getOrDefault(s1[left],0)+1);
            left++;
        }

        StringBuilder res = new StringBuilder(new String());
        for (int i = left; i < right; i++) {
            res.append(s1[left]);
        }
        return res.toString();*/
        HashMap<Character, Integer> mp1 = new HashMap<>();
        HashMap<Character, Integer> mp2 = new HashMap<>();
        char[] t1 = t.toCharArray();
        char[] s1 = s.toCharArray();
        int m = s1.length;

        // 统计 t
        for (char i : t1) {
            mp1.put(i, mp1.getOrDefault(i, 0) + 1);
        }

        int right = 0, left = 0;

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        // 用 valid 替代 containsAll
        int valid = 0;

        while (right < m) {
            char c = s1[right];
            right++;

            // 扩张窗口
            if (mp1.containsKey(c)) {
                mp2.put(c, mp2.getOrDefault(c, 0) + 1);
                if (mp2.get(c).equals(mp1.get(c))) {
                    valid++;
                }
            }

            // 收缩窗口
            while (valid == mp1.size()) {
                // 更新最小窗口
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }

                char d = s1[left];
                left++;

                if (mp1.containsKey(d)) {
                    if (mp2.get(d).equals(mp1.get(d))) {
                        valid--;
                    }
                    mp2.put(d, mp2.get(d) - 1);
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }

    public int maxSubArray(int[] nums) {
/*        int n=nums.length;
        int max=nums[0];
        int[] sum=new int[n];
        sum[0]=nums[0];
        for (int i = 1; i < n; i++) {
            sum[i] = sum[i-1] + nums[i];
        }
        for (int right =n-1; right > 0;right--) {
            int min =sum[0];
            for (int i = 0; i < right; i++) {
                min=Math.min(min,sum[i]);
            }
            max= Math.max(max, (sum[right] - min));
        }
        return max;*/
        int n = nums.length;
        int pre = nums[0];
        int max = nums[0];
        int min_pre = 0;
        for (int i = 0; i < n; i++) {
            if (i > 0)
                pre = pre + nums[i];
            max = Math.max(max, pre - min_pre);
            min_pre = Math.min(min_pre, pre);
        }
        return max;
    }

    public int[][] merge(int[][] intervals) {
/*        int[] nums=new int[10000];
        Arrays.fill(nums, -1);
        for(int[] a:intervals){
            for (int i = a[0]; i<=a[1]; i++) {
                nums[i]++;
            }
        }
        ArrayList<int[]> res=new ArrayList<>();
        int s=0;
        int end = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]>=0){
                s=i;
                while (nums[i]>=0){
                    i++;
                }
                end=i;
                res.add(new int[]{s,end});
            }
        }
        int[][] array = res.toArray(new int[res.size()][]);
        return array;*/
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] - o2[0];
            }
        });
        int s = intervals[0][0];
        int e = intervals[0][1];

        ArrayList<int[]> res = new ArrayList<>();
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            if (start <= e) {
                e = Math.max(e, end);
            } else {
                res.add(new int[]{s, e});
                s = start;
                e = end;
            }
        }
        res.add(new int[]{s, e});
        return res.toArray(new int[res.size()][]);
    }

    public void rotate(int[] nums, int k) {
/*        int n=nums.length;
        int nk=k%n;
        int[] r1=Arrays.copyOfRange(nums,0,n-nk);
        int[] r2=Arrays.copyOfRange(nums,n-nk,n);
        int[] a=IntStream.concat(Arrays.stream(r2), Arrays.stream(r1)).toArray();
        System.arraycopy(a,0,nums,0,n);*/

        int n = nums.length;
        k %= n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int l, int r) {
        while (l < r) {
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l++;
            r--;
        }
    }

    public int[] productExceptSelf(int[] nums) {
/*        int n=nums.length;
        int[] res=new int[n];
        int zero=0;
        int sum=1;


        for (int i = 0; i < n; i++) {
            if(nums[i]==0){
                zero++;
            }else {
                sum*=nums[i];
            }
        }
        for (int i = 0; i < n; i++) {
            if(zero>1){
                res[i]=0;
            }else if (zero==1&&nums[i]==0){
                res[i]=sum;
            }else if (zero==1&&nums[i]!=0){
                res[i]=0;
            }else{
                res[i]=sum/nums[i];
            }
        }
        return res;*/
        int n=nums.length;
        int[] lsum=new int[n];
        int[] rsum=new int[n];
        int[] res=new int[n];
        Arrays.fill(lsum,1);
        Arrays.fill(rsum,1);
        for (int i = 1; i < n; i++) {
            lsum[i]=lsum[i-1]*nums[i-1];
        }
        for (int i = n-2; i>=0 ; i--) {
            rsum[i]=rsum[i+1]*nums[i+1];
        }
        for (int i = 0; i < n; i++) {
            res[i]=lsum[i]*rsum[i];
        }
        return res;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] a = {1, 2, 3, 4};
        System.out.println(Arrays.toString(solution.productExceptSelf(a)));
    }

}






