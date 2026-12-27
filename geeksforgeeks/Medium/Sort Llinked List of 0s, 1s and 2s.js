/*
class Node {
    int data;
    Node next;

    Node(int d)
    {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node segregate(Node head) {
        if(head==null||head.next==null)
        {
            return head;
        }
        Node zerohead=new Node(-1);
        Node onehead=new Node(-1);
        Node twohead=new Node(-1);
        Node zero=zerohead;
        Node one=onehead;
        Node two=twohead;
        
        Node temp=head;
        
        while(temp!=null)
        {
            if(temp.data==0)
            {
                zero.next=temp;
                zero=zero.next;
            }
            else if(temp.data==1)
            {
                one.next=temp;
                one=one.next;
            }
            else
            {
                two.next=temp;
                two=two.next;
            }
            temp=temp.next;
        }
      if(onehead.next != null) {
          zero.next = onehead.next;
      } else {
          zero.next = twohead.next;
      }
        one.next=twohead.next;
        two.next=null;
    
        
        return zerohead.next;
        
        
    }
}