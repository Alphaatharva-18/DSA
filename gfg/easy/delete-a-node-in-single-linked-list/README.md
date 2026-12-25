# Linked List Delete at Position

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the **head** of a linked list and an integer **x**, delete the node at position x and return the updated head of the linked list.

 **Note** : Positions use 1-based indexing. If the only node is deleted, the list becomes empty and nothing is printed for it.

 **Examples:** 

```
Input: x = 4,

Output: 1 -> 2 -> 3 -> 5
Explanation: After deleting the node at the 4th position, the linked list is as

``` ```
Input: x = 6,

Output: 2 -> 5 -> 7 -> 8 -> 99
Explanation: After deleting the node at 6th position, the linked list is as

```

## Solution

**Language:** Java  
**Runtime:** 0.83 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T09:08:21.942Z  

```java
/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
    Node deleteNode(Node head, int x) {
        
        if(head == null )
        {
            return null;
        }
        if(x==1)
        {
            return head.next;
        }
        
        Node temp = head ; 
        Node prev = null;
        int idx =1;     
        
        while(temp!= null)
        {
            if(idx == x)
            {
                prev.next = temp.next;
                break; 
            }
            prev = temp;
            temp = temp.next;
            idx++;
        }
        return head ; 
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/delete-a-node-in-single-linked-list/1)