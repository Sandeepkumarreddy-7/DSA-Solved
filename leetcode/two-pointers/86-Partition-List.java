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
    public ListNode partition(ListNode head, int x) {
        if(head==null||head.next==null)

        {
            return head;
        }
        ListNode l=new ListNode(-1);
        ListNode a=l;
        ListNode r=new ListNode(-1);
        ListNode b=r;
        ListNode z=head;
        while(z!=null)
        {
            if(z.val<x)
            {
                l.next=z;
                l=l.next;
            }
            else 
            {
                r.next=z;
                r=r.next;
            }
            
            z=z.next;
        }
        r.next=null;
        l.next=b.next;
        return a.next;
       

        
    }
}