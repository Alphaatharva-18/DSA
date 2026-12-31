# Sum Of Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive number **n**. Find the sum of all the digits of n.

 **Examples:** 

```
Input: n = 687
Output: 21
Explanation: Sum of 687's digits: 6 + 8 + 7 = 21
``` ```
Input: n = 12
Output 3
Explanation: Sum of 12's digits: 1 + 2 = 3

```

## Solution

**Language:** Java  
**Runtime:** 0.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T17:48:20.534Z  

```java
class Solution {
    public int sumOfDigits(int n) {
        
        int mod = 0 ;
        if (n==0)
        {
            return 0;
        }
        
        int a = n % 10 ; 
        mod = mod + a; 
         n = n / 10 ; 
         
        return mod + sumOfDigits(n);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-digits1742/1)