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
    public ListNode removeNthFromEnd(ListNode head, int n)
    {
        ListNode temp = head ; 
        int size =0;

        while(temp !=null)
        {
            temp = temp.next;
            size ++ ;
        }

        if(n==size)
        {
            head = head.next;
            return head;
        }
        temp = head ; 

        //Node prev = null ; 
        int i=0;
        while(i<(size-n-1))
        {
           temp = temp.next;
           i++; 
        }
        temp.next = temp.next.next ; 
        return head;
    }
}