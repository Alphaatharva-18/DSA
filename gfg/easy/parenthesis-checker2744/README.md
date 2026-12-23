# Parenthesis Checker

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, composed of different combinations of '(', ')', '{', '}', '[', ']'. Determine whether the Expression is balanced or not. An expression is balanced if:

- Each opening bracket has a corresponding closing bracket of the same type.
- Opening brackets must be closed in the correct order.

 **Examples :** 

```
Input: s = "[{()}]"
Output: true
Explanation: All the brackets are well-formed.
``` ```
Input: s = "[()()]{}"
Output: true
Explanation: All the brackets are well-formed.

``` ```
Input: s = "([]"
Output: false
Explanation: The expression is not balanced as there is a missing ')' at the end.

``` ```
Input: s = "([{]})"
Output: false
Explanation: The expression is not balanced as there is a closing ']' before the closing '}'.
```

## Solution

**Language:** Java  
**Runtime:** 0.23 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:33:36.701Z  

```java
class Solution {
    public boolean isBalanced(String s) {
        
        Stack <Character> c = new Stack <>();
        
        for(int i=0 ; i<s.length();i++)
        {
            char ch = s.charAt(i);
            
            if(ch == '{' || ch == '('|| ch =='[')
            {
                c.push(ch);
            }
            else
            {
                if(c.isEmpty())
                {
                    return false ; 
                }
                else
                {
                    if(ch == ')' && c.peek() == '(' ||
                       ch == '}' && c.peek() == '{' ||
                       ch == ']' && c.peek() == '[' )
                      {
                          c.pop();
                      } 
                      else 
                      {
                          return false ; 
                      }
                      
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/parenthesis-checker2744/1)