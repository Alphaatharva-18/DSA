# Largest in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[].** The task is to find the largest element and return it.

 **Examples:** 

```
Input: arr[] = [1, 8, 7, 56, 90]
Output: 90
Explanation: The largest element of the given array is 90.
``` ```
Input: arr[] = [5, 5, 5, 5]
Output: 5
Explanation: The largest element of the given array is 5.
``` ```
Input: arr[] = [10]
Output: 10
Explanation: There is only one element which is the largest.
```

## Solution

**Language:** Java  
**Runtime:** 0.75 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T18:01:48.585Z  

```java
class Solution {
    public int largest(int[] nums)
    {
        return findMax(nums, 0);
    }

    public int findMax(int[] nums, int i)
    {
        // Base case
        if(i == nums.length - 1)
        {
            return nums[i];
        }

        // Recursive call
        int max = findMax(nums, i + 1);

        // Compare elements
        if(nums[i] > max)
        {
            max = nums[i];
        }

        return max;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-element-in-array4009/1)