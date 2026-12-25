# Reverse Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the **head** of a singly linked list, reverse the linked list and return the head of the reversed list.

 **Examples:** 

```
Input:

Output: 4 -> 3 -> 2 -> 1
Explanation: After reversing the linked list

``` ```
Input: 

Output: 8 -> 9 -> 10 -> 7 -> 2
Explanation: After reversing the linked list

``` ```
Input: 

Output: 8
Explanation:

```

## Solution

**Language:** Java  
**Runtime:** 1.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T10:28:45.078Z  

```java
/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node reverseList(Node head) {
        Node prev = null ; 
        Node curr = head ; 
        Node next = null ;
        
        while(curr != null)
        {
           next = curr.next ; 
            curr.next = prev ;
            prev = curr;
            curr = next ; 
        }
        return prev ; 
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-a-linked-list/1)