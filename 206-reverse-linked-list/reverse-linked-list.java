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
    public ListNode reverseList(ListNode head) {
         Stack<Integer> s=new Stack<>();
         ListNode temp=head;
         while(temp!=null)
         {
            s.add(temp.val);
            temp=temp.next;
         }
         ListNode r=new ListNode();
         ListNode c=r;

         while(!s.isEmpty())
         {
            c.next=new ListNode(s.pop());
            c=c.next;
         }

         return r.next; 
    }
}