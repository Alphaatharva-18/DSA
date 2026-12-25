/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
    Node deleteNode(Node head, int x) {
        
        if(head == null )
        {
            return null;
        }
        if(x==1)
        {
            return head.next;
        }
        
        Node temp = head ; 
        Node prev = null;
        int idx =1;     
        
        while(temp!= null)
        {
            if(idx == x)
            {
                prev.next = temp.next;
                break; 
            }
            prev = temp;
            temp = temp.next;
            idx++;
        }
        return head ; 
    }
}