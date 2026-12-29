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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        //--------------Bruete Force--------------------------------------
        // int cnt=0;
        // ListNode temp=head;
        // while(temp!=null)
        // {
        //     cnt++;
        //     temp=temp.next;
        // }
        // if(cnt==n)
        // {
        //     head=head.next;
        //     return head;
        // }
        // int res=cnt-n;
        // temp=head;
        // while(temp!=null)
        // {
        //     res--;
        //     if(res==0)
        //     {
        //         break;
        //     }
        //     temp=temp.next;
        // }
        // temp.next=temp.next.next;

        // return head;

        //-----------------------optimal----------------
        ListNode fast=head;
        ListNode slow=head;
        for(int i=0;i<n;i++)

        {
            fast=fast.next;
        }
        if(fast==null)
        {
            return head.next;
        }

       
        while(fast.next!=null)//because slow pointing exactly n nodes bck dont mv to untill null
        {
            slow=slow.next;
            fast=fast.next;
        }
        
        slow.next=slow.next.next;

        return head;

    }
}