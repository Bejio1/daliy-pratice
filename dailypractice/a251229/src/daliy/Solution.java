package daliy;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

     class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode rotateRight(ListNode head, int k) {
         int n=0;
         ListNode a1=head;
         while (a1.next!=null){
             n++;
             a1=a1.next;
         }
         a1.next=head;
         for (int i=0;i<k;i++) {
             head = head.next;
         }
         a1=head;
         for (int i=0;i<n;i++){
            a1=a1.next;
         }
         a1.next=null;
         return head;
    }

    public static void main(String[] args) {
        int j = 0 ;
        for(int i=0;i<100;i++) j = j++ ;
        System.out.println(j);

    }

}