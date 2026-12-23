# Histogram Max Rectangular Area

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a histogram represented by an array **arr[]**, where each element of the array denotes the height of the bars in the histogram. All bars have the same width of 1 unit.

Find the **largest** rectangular area possible in the given histogram, where the rectangle can be formed using a number of contiguous bars.

 **Examples:** 

```
Input: arr[] = [60, 20, 50, 40, 10, 50, 60]
 
Output: 100
Explanation: We get the maximum by picking bars highlighted above in green (50, and 60). The area is computed = 50 * 2 = 100.

``` ```
Input: arr[] = [3, 5, 1, 7, 5, 9]
Output: 15
Explanation: We get the maximum by picking bars 7, 5 and 9. The area is computed = 5 * 3 = 15.
``` ```
Input: arr[] = [3]
Output: 3
Explanation: In this example the largest area would be 3 of height 3 and width 1.
```

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T18:57:07.468Z  

```java
class Solution {
    public static int getMaxArea(int arr[]) {
        
        Stack <Integer> s = new Stack<>();
        int nextSmallerLeft []= new int[arr.length];
        int nextSmallerRight [] = new int [arr.length];
        
        // next Smaller Left 
         for(int i=0 ; i<arr.length ;  i++)
        {
            int currentElement = arr[i];
            
            while(!s.isEmpty() && currentElement <= arr[s.peek()])
            {
                s.pop();
            }
            
            if(s.isEmpty())
            {
                nextSmallerLeft[i]= -1 ; 
            }
            else 
            {
                nextSmallerLeft[i]= s.peek();
            }
            s.push(i);
        }
        
        s.clear();
        //  next Smaller Right 
         
       
        for(int i=arr.length -1 ; i>=0 ;  i--)
        {
            int currentElement = arr[i];
            
            while(!s.isEmpty() && currentElement <= arr[s.peek()])
            {
                s.pop();
            }
            
            if(s.isEmpty())
            {
                nextSmallerRight[i]= arr.length ; 
            }
            else 
            {
                nextSmallerRight[i]= s.peek();
            }
            s.push(i);
        }
        int max=0;
        for(int i =0 ; i < arr.length ; i++)
        {
             
            int area = arr[i] * ( nextSmallerRight[i]- nextSmallerLeft[i] - 1); 
            max = Math.max(area,max);
        }
        return max; 
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-rectangular-area-in-a-histogram-1587115620/1)