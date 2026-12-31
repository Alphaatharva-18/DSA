# Power of Three

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `n`, return *`true` if it is a power of three. Otherwise, return `false`*.

An integer `n` is a power of three, if there exists an integer `x` such that `n == 3x`.

 

Original
Java
 **Example 1:** 

```
Input: n = 27
Output: true
Explanation: 27 = 33

```

 **Example 2:** 

```
Input: n = 0
Output: false
Explanation: There is no x where 3x = 0.

```

 **Example 3:** 

```
Input: n = -1
Output: false
Explanation: There is no x where 3x = (-1).

```

 

 **Constraints:** 

- `-231 <= n <= 231 - 1`

 

 **Follow up:** Could you solve it without loops/recursion?

## Solution

**Language:** Java  
**Runtime:** 24 ms (beats 95.16%)  
**Memory:** 45.7 MB (beats 11.21%)  
**Submitted:** 2026-12-31T17:31:15.761Z  

```java
class Solution {
    public boolean isPowerOfThree(int n)
    {
        return check(n, 1);
    }

    public boolean check(int n, long i)
    {
        if(i == n)
        {
            return true;
        }

        if(i > n)
        {
            return false;
        }

        return check(n, i * 3);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/power-of-three/)