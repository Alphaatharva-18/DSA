# Palindrome Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the **head**  of a singly linked list of positive integers. You have to check if the given linked list is palindrome or not.

 **Examples:** 

```
Input:
   
Output: true
Explanation: The given linked list is 1 -> 2 -> 1 -> 1 -> 2 -> 1, which is a palindrome.

``` ```
Input:
   
Output: false
Explanation: The given linked list is 10 -> 20 -> 30 -> 40 -> 50, which is not a palindrome.
```

## Solution

**Language:** Java  
**Runtime:** 1.53 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T12:12:04.927Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-linked-list-is-pallindrome/1)