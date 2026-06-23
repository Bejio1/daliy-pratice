package linklist;

import type.ListNode;

import java.util.Arrays;

/**
 * @author shengkun
 * @version V1.0
 * Copyright (c) 2026, wnagsk030913@gmail.com All Rights Reserved.
 * @ProjectName:leetcode
 * @Title: t2130
 * @Package linklist
 * @Description:
 * @date 2026/6/14 16:06
 */

public class t2130 {
    public int pairSum(ListNode head) {
        int n=0;
        ListNode node1=new ListNode(head.val,head.next);
        while(head.next!=null){
            n++;
            head=head.next;
        }
        int[] sum=new int[n/2];
        for(int i=0;i<n/2;i++){
            sum[i]+=node1.val;
            node1=node1.next;
        }
        for(int i=0;i<n/2;i++){
            sum[n/2-i]+=node1.val;
            node1=node1.next;
        }
        Arrays.sort(sum);
        return sum[n/2];
    }
}