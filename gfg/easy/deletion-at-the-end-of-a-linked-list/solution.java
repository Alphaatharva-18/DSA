/* Linked List Node Structure
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
}
*/

class Solution {
    public Node removeLastNode(Node head) {
        Node temp = head ; 
        Node prev =null ; 
        
        if(head == null || head.next == null)
        {
            return null;
        }
        
        while(temp.next!= null)
        {
            prev = temp;
            temp=temp.next;
        }
        
        prev.next = null ; 
        return head ; 
    }
}