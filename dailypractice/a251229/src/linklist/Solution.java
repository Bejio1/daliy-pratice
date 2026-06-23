package linklist;


import type.ListNode;

class Solution {
    public ListNode reverseList(ListNode head) {

       if(head==null){
        return null;
       }
       if(head.next==null){
           return head;
       }
       ListNode now=head;
       ListNode nxt=head.next;
       head.next=null;
       while (nxt!=null){
           ListNode temp=nxt.next;
           nxt.next=now;
           now=nxt;
           nxt=temp;
       }
       return now;
    }

}