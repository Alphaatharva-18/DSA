# Check Redundant Brackets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string of balanced expression **s**, check if it contains a redundant parenthesis or not. A set of parenthesis are redundant if the same sub-expression is surrounded by unnecessary or multiple brackets. **Note:**  Expression may contain **+, -, *,** and **/** operators. Given expression is  **valid**  and there are  **no white**  spaces present. **Examples:** 

```
Input: s = "((a+b))"
Output: true 
Explanation: ((a+b)) can reduced to (a+b).
``` ```
Input: s = "(a+(b)/c)"
Output: true
Explanation: (a+(b)/c) can reduced to (a+b/c) because b is surrounded by () which is redundant.

``` ```
Input: s = "(a+b+(c+d))"
Output: false
Explanation:(a+b+(c+d)) doesn't have any redundant or multiple brackets.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T17:27:37.499Z  

```java
class Solution {
    public boolean checkRedundancy(String s) {
        
        Stack <Character> c = new Stack<>();
        
        for(int i=0 ; i<s.length();i++)
        {
            char ch = s.charAt(i);
            
            if(ch == ')')
            {
                int count =0 ;
                
                while(!c.isEmpty() && c.peek() != '(')
                {
                    c.pop();
                    count++ ; 
                }
                if(count < 2)
                {
                   return true ; 
                }
                else 
                {
                   c.pop() ; 
                }
            }
            else 
            {
                c.push(ch);
            }
        }
        return false ; 
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/expression-contains-redundant-bracket-or-not/1)