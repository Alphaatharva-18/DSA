/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/


class Solution {
    
     public static Node midFinder(Node head)
        {
            Node slow = head ; 
            Node fast = head ; 
            
            while(fast !=null && fast.next !=null)
            {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }
        
    public boolean isPalindrome(Node head) 
    {
        
        Node curr = midFinder(head);
        Node prev = null;
        Node next = null;
        
        while(curr!=null)
        {
            next = curr.next;
            curr.next = prev ; 
            prev = curr;
            curr=next;
        }
        
        Node right = prev;
        Node left = head;
        
        while(right!=null)
        {
            if(left.data != right.data)
            {
                return false ; 
            }
            left=left.next;
            right =right.next;
        }
        return true;
    }
}