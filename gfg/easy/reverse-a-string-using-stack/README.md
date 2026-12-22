# Reverse Using Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, the task is to reverse the string using stack.

 **Examples:** 

```
Input: s ="GeeksforGeeks"
Output: skeeGrofskeeG

``` ```
Input: s ="Geek"
Output: keeG
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T16:51:35.700Z  

```java
class Solution {
    public String reverse(String s) {
        
        Stack <Character> st = new Stack <>();
        
        int idx = 0;
        
        while(idx<s.length())
        {
            st.push(s.charAt(idx));
            idx++;
        }
        
        StringBuilder sb = new StringBuilder("");
        
        while(!st.isEmpty())
        {
            char top= st.pop();
            sb.append(top);
        }
        return sb.toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reverse-a-string-using-stack/1)