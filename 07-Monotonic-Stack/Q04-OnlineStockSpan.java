# Q4 - Online Stock Span

**LeetCode:** [901 - Online Stock Span](https://leetcode.com/problems/online-stock-span/)

**Difficulty:** Medium

**Pattern:** Monotonic Stack

```java
import java.util.*;

class StockSpanner {

    private Stack<int[]> stack;

    public StockSpanner() {
        stack = new Stack<>();
    }

    public int next(int price) {

        int span = 1;

        while (!stack.isEmpty() && stack.peek()[0] <= price) {

            span += stack.pop()[1];
        }

        stack.push(new int[]{price, span});

        return span;
    }
}
```

## Dry run

Input prices:

`100, 80, 60, 70, 60, 75, 85`

| Price | Stack operation | Span |
|---:|---|---:|
| 100 | Push (100, 1) | 1 |
| 80 | Push (80, 1) | 1 |
| 60 | Push (60, 1) | 1 |
| 70 | Pop (60, 1), push (70, 2) | 2 |
| 60 | Push (60, 1) | 1 |
| 75 | Pop (60, 1), (70, 2), (80, 1) | 4 |
| 85 | Pop (75, 4), (100 is greater, stop) | 6 |

<badge color="success">Output</badge>

```text
[1, 1, 1, 2, 1, 4, 6]
```

## Complexity analysis

- **Time Complexity:** O(1) amortized per `next()` call; O(n) total for n calls.
- **Space Complexity:** O(n) in the worst case.

## Key learning

- Use a decreasing monotonic stack.
- Store both price and accumulated span.
- Pop prices that are less than or equal to the current price.
- Add their spans instead of counting individual days again.

### Connection with previous questions

| Problem | Stack stores |
|---|---|
| Q1 – Next Greater Element I | Values |
| Q2 – Next Greater Element II | Values |
| Q3 – Daily Temperatures | Indices |
| Q4 – Online Stock Span | Price + Span |

**Important:** Q3 and Q4 are closely related. Both find the next/previous greater boundary, but Q4 compresses consecutive days using accumulated spans.

**Status:** Mark complete once accepted on LeetCode.
