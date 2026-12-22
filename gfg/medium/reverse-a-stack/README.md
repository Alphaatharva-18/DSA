# Reverse a Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a stack **st[]**, reverse the order of its elements. The input array represents the stack from bottom to top, where the last element is the top. Print the reversed stack from bottom to top.

 **Examples:** 

```
Input: st[] = [1, 2, 3, 4]
Output: [4, 3, 2, 1]
Explanation: After reversing, the old top is at the bottom and the old bottom is the new top.

``` ```
Input: st[] = [3, 2, 1]
Output: [1, 2, 3]
Explanation: After reversing, the old top is at the bottom and the old bottom is the new top.

```

## Solution

**Language:** Java  
**Runtime:** 0.51 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T17:23:13.457Z  

```java
class Solution
{
    public void reverseStack(Stack<Integer> st)
    {
        if(st.isEmpty())
        {
             return ; 
        }

        int top =st.pop();
        reverseStack(st);
        pushAtButtom(st,top);
        }   

    public  void pushAtButtom(Stack <Integer> s , int data)
    {
        if(s.isEmpty())
        {
            s.push(data);
            return;
        }
            int top = s.pop();
            pushAtButtom(s,data);
            s.push(top);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-a-stack/1)