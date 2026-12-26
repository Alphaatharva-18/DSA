# Factorial

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer, **n**. Find the factorial of **n**.

 **Examples :** 

```
Input: n = 5
Output: 120
Explanation: 1 x 2 x 3 x 4 x 5 = 120
``` ```
Input: n = 4
Output: 24
Explanation: 1 x 2 x 3 x 4 = 24
```

## Solution

**Language:** Java  
**Runtime:** 0.15 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T11:09:16.965Z  

```java
class Solution {
    int factorial(int n) {
        
        if( n== 0 || n==1)
        {
            return 1 ; 
        }
        
        //System.out.println(n);
        return n * factorial(n-1);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/factorial5739/1)