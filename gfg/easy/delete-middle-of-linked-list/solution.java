/* Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public Node deleteMid(Node head) {
    
    Node temp = head ; 
    Node prev = null ; 
    int size =0;
    
    while (temp != null)
    {
        temp = temp.next;
        size ++;
    }
    
    temp = head ; 
    int idx =0 ; 
    
    if(head == null || head.next == null)
    {
        return null;
    }
    
    if(size%2==0)
    {
        while(temp!=null)
        {
            if(idx == (size/2))
            {
                prev.next = temp.next;
                break;
            }
            prev =temp;
            temp=temp.next ; 
            idx++;
        }
    }
    else
    {
         while(temp!=null)
        {
            if(idx == size/2)
            {
                prev.next = temp.next;
                break;
            }
            prev =temp;
            temp=temp.next ; 
            idx++;
        }
    }
    return head ;     
    }
}