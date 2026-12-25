# Deletion at End of Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a Linked List, delete the tail (i.e., the last node) of the Linked List and return the new **head** of the modified Linked List.

 **Examples:** 

```
Input: head[] = [1, 2, 3, 4, 5]

Output: 1 -> 2 -> 3 -> 4
Explanation: After deleting tail from the given linked list, we'll be left with just 1 -> 2 -> 3 -> 4.

``` ```
Input: head[] = [3, 12, 15]

Output: 3 -> 12
Explanation: After deleting tail from the given linked list, we'll be left with just 3 -> 12.

```

## Solution

**Language:** Java  
**Runtime:** 1.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T08:55:20.452Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/deletion-at-the-end-of-a-linked-list/1)