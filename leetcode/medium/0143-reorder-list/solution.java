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
    public void reorderList(ListNode head) {
     ListNode slow = head ; 
        ListNode fast = head ; 
        // step 1 -- find the mid 
        while(fast != null && fast.next !=null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        // step 2 --- reverse the linked list form mid 
        ListNode temp = slow ; 
        ListNode curr = temp.next ; 
        slow.next = null;
        ListNode next = null ;
        ListNode prev = null ; 

        while(curr !=null)
        {
            next = curr.next ; 
            curr.next= prev ; 
            prev = curr ; 
            curr = next ; 
        }
        // step 3 --- merging zig 
        ListNode left = head ; 
        ListNode right = prev ; 
        ListNode templ , tempr = null ; 
        
        while(right !=null)
        {
            templ = left.next ;
            left.next = right ; 
            tempr = right.next;
            right.next = templ ;

            left=templ;
            right =tempr;
        }
    }
}  