/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
} */
class Solution {
    public static void removeLoop(Node head) {
       
       Node slow=head ;
       Node fast = head ; 
       boolean flag = false ; 
       
       while(fast != null && fast.next !=null)
       {
           slow = slow.next;
           fast = fast.next.next;
           
           if(slow == fast)
           {
               flag =true ;
               break; 
           }
       }
       if(flag == false)
       {
           return;
       }
       
       slow=head ; 
      // Node prev=null; 
       
       while(slow!=fast)
       {
           //prev = fast;
           slow=slow.next;
           fast=fast.next;
       }
       
       while (slow!=fast.next)
       {
           fast =fast.next;
       }
       fast.next=null;
       // prev.next=null;
    }
}