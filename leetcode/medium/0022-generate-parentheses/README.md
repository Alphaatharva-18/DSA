# Generate Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given `n` pairs of parentheses, write a function to *generate all combinations of well-formed parentheses*.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]

```

 **Example 2:** 

```
Input: n = 1
Output: ["()"]

```

 

 **Constraints:** 

- `1 <= n <= 8`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 59.52%)  
**Memory:** 44.8 MB (beats 7.27%)  
**Submitted:** 2026-12-30T17:36:14.806Z  

```java
class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> list = new ArrayList<>();

        generate(n, 0, 0, "", list);

        return list;
    }

    public void generate(int n, int open, int close,
                         String str, List<String> list) {

        // Base case
        if (open == n && close == n) {
            list.add(str);
            return;
        }

        // Choice 1
        if (open < n) {
            generate(n, open + 1, close, str + "(", list);
        }

        // Choice 2
        if (close < open) {
            generate(n, open, close + 1, str + ")", list);
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/generate-parentheses/)