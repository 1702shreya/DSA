/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public int lengthcycle(ListNode slow)
    {   ListNode temp=slow;
    int l=0;
        do{
            temp=temp.next;
            l++;
        }while(temp!=slow);
        return l;
    }
    public ListNode detectCycle(ListNode head) {
         ListNode fast=head;
        ListNode slow=head;
          int length=0;
        while(fast!=null && fast.next!=null)
        {
            fast=fast.next.next;
            slow=slow.next;
          
            if(fast==slow)
             {
               
               length=lengthcycle(slow);
               break;
             }
            
        }
       
if(length==0)   return null;
        ListNode f=head;
        ListNode s=head;

        while(length>0)
        {
            s=s.next;
            length--;
        }
        while(f!=s)
        {
            f=f.next;
            s=s.next;
        }
        return s;
    }
}