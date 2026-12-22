# Q3 - Daily Temperatures

**LeetCode:** [739 - Daily Temperatures](https://leetcode.com/problems/daily-temperatures/)

**Difficulty:** Medium

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;

        int[] answer = new int[n];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {

            // Resolve previous colder days
            while (!stack.isEmpty() &&
                   temperatures[i] > temperatures[stack.peek()]) {

                int previousIndex = stack.pop();

                answer[previousIndex] = i - previousIndex;
            }

            // Store current index
            stack.push(i);
        }

        return answer;
    }
}
```

## Dry run

Input:

```text
temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
```

| Current day | Temperature | Stack operation |
|---:|---:|---|
| 0 | 73 | Push 0 |
| 1 | 74 | Pop 0, answer[0] = 1; push 1 |
| 2 | 75 | Pop 1, answer[1] = 1; push 2 |
| 3 | 71 | Push 3 |
| 4 | 69 | Push 4 |
| 5 | 72 | Pop 4 and 3; answers = 1 and 2; push 5 |
| 6 | 76 | Pop 5 and 2; answers = 1 and 4; push 6 |
| 7 | 73 | Push 7 |

Indices left in the stack have no warmer future day, so their answers remain `0`.

<badge color="success">Output</badge>

```text
[1, 1, 4, 2, 1, 1, 0, 0]
```

## Complexity analysis

- **Time Complexity:** O(n) – Every index is pushed and popped at most once.
- **Space Complexity:** O(n) – Stack can hold up to n indices.

## Key learning

- Store indices when the answer depends on distance or position.
- A decreasing stack keeps unresolved temperatures.
- A warmer temperature resolves all smaller temperatures at the top.
- Each element is processed at most twice: one push and one pop.

### Connection with previous questions

| Problem | What the stack finds |
|---|---|
| Q1 – Next Greater Element I | Next greater value |
| Q2 – Next Greater Element II | Next greater value in a circular array |
| Q3 – Daily Temperatures | Distance to next greater value |

**Remember:** Q3 is essentially a next-greater-element problem where the answer is the distance, not the value.

**Status:** Mark complete once accepted on LeetCode.
