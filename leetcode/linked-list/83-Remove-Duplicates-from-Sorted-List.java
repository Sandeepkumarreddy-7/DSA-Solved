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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null||head.next==null)
        {
            return head;
        }
        ListNode dummy=new ListNode(-1);
        ListNode p=head;
        ListNode q=head.next;
        ListNode dummyhead=dummy;
        ListNode j=dummy;
        ListNode f=new ListNode(p.val);
        dummy.next=f; 
        j=f;
               
        while(q!=null)
        {
            if(p.val==q.val)
            {
                q=q.next;
                p=p.next;
            }
            else
            {
                ListNode t=new ListNode(q.val);
                j.next=t;
                j=j.next;
                q=q.next;
                p=p.next;
                
            }


        }
        return dummyhead.next;

    }
}