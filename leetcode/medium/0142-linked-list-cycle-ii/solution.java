/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head)
    {
        ListNode slow = head;
        ListNode fast = head ; 
        boolean flage= false;

        while(fast !=null && fast.next !=null)
        {
            slow = slow.next;
            fast = fast.next.next;
            

            if(slow == fast)
            {
                flage = true ; 
                break ; 
            } 
        }
        if(flage == false)
        {
            return null; 
        }

        slow = head ; 
        ListNode prev = null ; 

        while(slow != fast)
        {   
            prev = fast ;
            slow = slow.next ; 
            fast = fast.next ; 
        }

        while (fast.next != slow)
        {
            fast = fast.next;
        }
        
        fast.next = null;
    return slow ;  
    }
}