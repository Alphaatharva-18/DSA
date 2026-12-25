# Delete Middle of Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a singly linked list, delete the middle of the linked list.

Note:

- If there are even nodes, then there would be two middle nodes, we need to delete the second middle element.
- If the input linked list has a single node, then it should return **NULL.** 

 **Examples:** 

```
Input: LinkedList: 1->2->3->4->5
Output: 1->2->4->5
Explanation:

``` ```
Input: LinkedList: 2->4->6->7->5->1
Output: 2->4->6->5->1
Explaination:

``` ```
Input: LinkedList: 7 
Output: <empty linked list>
Explanation: There was only one node and it was deleted.
```

 **Constraints:** 1 <= number of nodes <= 105 1 <= node->data <= 109

## Solution

**Language:** Java  
**Runtime:** 1.84 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T09:41:51.751Z  

```java
/* Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public Node deleteMid(Node head) {
    
    Node temp = head ; 
    Node prev = null ; 
    int size =0;
    
    while (temp != null)
    {
        temp = temp.next;
        size ++;
    }
    
    temp = head ; 
    int idx =0 ; 
    
    if(head == null || head.next == null)
    {
        return null;
    }
    
    if(size%2==0)
    {
        while(temp!=null)
        {
            if(idx == (size/2))
            {
                prev.next = temp.next;
                break;
            }
            prev =temp;
            temp=temp.next ; 
            idx++;
        }
    }
    else
    {
         while(temp!=null)
        {
            if(idx == size/2)
            {
                prev.next = temp.next;
                break;
            }
            prev =temp;
            temp=temp.next ; 
            idx++;
        }
    }
    return head ;     
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/delete-middle-of-linked-list/1)