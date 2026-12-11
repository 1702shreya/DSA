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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
       ListNode head=list1;
       ListNode m=head;
       ListNode h2=list2;
       ListNode t2=h2;
       while(t2.next!=null)
       {
        t2=t2.next;
       }
       int c=0;
       ListNode prevA = null;
       while(head.next!=null)
       {
              if(c==a-1)
              {
                prevA = head;
              }
              if(c==b)
              {
                 t2.next=head.next;
                 break;
              }
              head=head.next;
              c++;
       }
         prevA.next=h2;
        return m;

    }
}