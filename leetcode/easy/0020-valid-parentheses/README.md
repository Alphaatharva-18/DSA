# Valid Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

- Open brackets must be closed by the same type of brackets.
- Open brackets must be closed in the correct order.
- Every close bracket has a corresponding open bracket of the same type.

 

Original
Java
 **Example 1:** 

 **Input:** s = "()"

 **Output:** true

 **Example 2:** 

 **Input:** s = "()[]{}"

 **Output:** true

 **Example 3:** 

 **Input:** s = "(]"

 **Output:** false

 **Example 4:** 

 **Input:** s = "([])"

 **Output:** true

 **Example 5:** 

 **Input:** s = "([)]"

 **Output:** false

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `s` consists of parentheses only `'()[]{}'`.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 55.85%)  
**Memory:** 43.5 MB (beats 5.81%)  
**Submitted:** 2026-12-23T16:19:16.471Z  

```java
class Solution {
    public boolean isValid(String s) {

        Stack <Character> c = new Stack <>();

        for(int i=0 ;i<s.length() ; i++)
        {
            if((s.charAt(i))== '{'|| (s.charAt(i))== '(' || (s.charAt(i))=='[')
            {
                c.push(s.charAt(i));
            }
            else 
            {
                if(c.isEmpty())
                {
                    return false ;  
                }
            
            if(s.charAt(i)==')'  && c.peek()=='('|| 
                s.charAt(i)=='}'&& c.peek()=='{' ||
               s.charAt(i)==']'&& c.peek()== '[')
            {
                c.pop();
            }
            else 
            {
                return false ; 
            }
        }
        }
        if(c.isEmpty())
        {
            return true;
        }
        else 
        {
            return false;
        }

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-parentheses/)