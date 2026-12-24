/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        this.data = x;
        this.next = null;
    }
} */
class Solution {
    public Node insertPos(Node head, int pos, int val) 
    {
        Node newNode = new Node (val);

                    Node temp = head ; 
                    int idx = 0;
                    
                    if(pos == 1)
                    {
                        newNode.next = head;
                        head = newNode;
                        return head;
                    }

                    while (temp != null)
                    {
                        idx++;
                        if(idx == pos-1)
                        {
                            newNode.next = temp.next ; 
                            temp.next = newNode; 
                             
                            break;
                        }
                        temp = temp.next ; 
                    }
       return head ;  
    }
}