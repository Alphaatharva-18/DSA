# Online Stock Span

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Design an algorithm that collects daily price quotes for some stock and returns **the span** of that stock's price for the current day.

The **span** of the stock's price in one day is the maximum number of consecutive days (starting from that day and going backward) for which the stock price was less than or equal to the price of that day.

- For example, if the prices of the stock in the last four days are `[7,2,1,2]` and the price of the stock today is 2, then the span of today is 4 because starting from today, the price of the stock was less than or equal to 2 for 4 consecutive days.
- Also, if the prices of the stock in the last four days is `[7,34,1,2]` and the price of the stock today is `8`, then the span of today is `3` because starting from today, the price of the stock was less than or equal `8` for `3` consecutive days.

Implement the `StockSpanner` class:

- `StockSpanner()` Initializes the object of the class.
- `int next(int price)` Returns the **span** of the stock's price given that today's price is `price`.

 

 **Example 1:** 

```
Input
["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
[[], [100], [80], [60], [70], [60], [75], [85]]
Output
[null, 1, 1, 1, 2, 1, 4, 6]

Explanation
StockSpanner stockSpanner = new StockSpanner();
stockSpanner.next(100); // return 1
stockSpanner.next(80); // return 1
stockSpanner.next(60); // return 1
stockSpanner.next(70); // return 2
stockSpanner.next(60); // return 1
stockSpanner.next(75); // return 4, because the last 4 prices (including today's price of 75) were less than or equal to today's price.
stockSpanner.next(85); // return 6

```

 

 **Constraints:** 

- `1 <= price <= 105`
- At most `104` calls will be made to `next`.

## Solution

**Language:** Java  
**Runtime:** 575 ms (beats 5.36%)  
**Memory:** 52.6 MB (beats 96.30%)  
**Submitted:** 2026-12-23T09:37:43.571Z  

```java
class StockSpanner {

    ArrayList<Integer> arr;

    public StockSpanner() {
        arr = new ArrayList<>();
    }

    public int next(int price) {

        arr.add(price);
        int span = 0;

        for (int i = arr.size() - 1; i >= 0; i--) {

            if (arr.get(i) <= price) {
                span++;
            } else {
                break;
            }
        }

        return span;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/online-stock-span/)