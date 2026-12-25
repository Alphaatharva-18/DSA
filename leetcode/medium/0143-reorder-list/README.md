# Reorder List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given the head of a singly linked-list. The list can be represented as:

```
L0 → L1 → … → Ln - 1 → Ln

```

 *Reorder the list to be on the following form:* 

```
L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …

```

You may not modify the values in the list's nodes. Only nodes themselves may be changed.

 

 **Example 1:** 

```
Input: head = [1,2,3,4]
Output: [1,4,2,3]

```

 **Example 2:** 

```
Input: head = [1,2,3,4,5]
Output: [1,5,2,4,3]

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[1, 5 * 104]`.
- `1 <= Node.val <= 1000`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 94.56%)  
**Memory:** 48.8 MB (beats 36.60%)  
**Submitted:** 2026-12-25T18:36:52.614Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/reorder-list/)