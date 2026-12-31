# Count the Digits That Divide a Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `num`, return *the number of digits in `num` that divide* `num`.

An integer `val` divides `nums` if `nums % val == 0`.

 

Original
Java
 **Example 1:** 

```
Input: num = 7
Output: 1
Explanation: 7 divides itself, hence the answer is 1.

```

 **Example 2:** 

```
Input: num = 121
Output: 2
Explanation: 121 is divisible by 1, but not 2. Since 1 occurs twice as a digit, we return 2.

```

 **Example 3:** 

```
Input: num = 1248
Output: 4
Explanation: 1248 is divisible by all of its digits, hence the answer is 4.

```

 

 **Constraints:** 

- `1 <= num <= 109`
- `num` does not contain `0` as one of its digits.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.8 MB (beats 17.76%)  
**Submitted:** 2026-12-31T17:55:33.838Z  

```java
class Solution {
    public int countDigits(int num)
    {
        return check(num, num);
    }

    public int check(int num, int n)
    {
        if(n == 0)
        {
            return 0;
        }

        int a = n % 10;
        int count = 0;

        // Check whether a divides num
        if(num % a == 0)
        {
            count ++; 
        }

        // Reduce n
        n = n/10 ; 

        // Return count + recursive call
       return count +  check (num , n );
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-the-digits-that-divide-a-number/)