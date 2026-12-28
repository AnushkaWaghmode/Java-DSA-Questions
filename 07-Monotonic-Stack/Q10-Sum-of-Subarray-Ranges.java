# Q10 - Sum of Subarray Ranges

**LeetCode:** [2104 - Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/)

**Difficulty:** Medium

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        Stack<Integer> stack = new Stack<>();

        // Calculate sum of subarray maximums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] < nums[i])) {

                int index = stack.pop();

                int left = stack.isEmpty()
                        ? index + 1
                        : index - stack.peek();

                int right = i - index;

                sumMax += (long) nums[index] * left * right;
            }

            stack.push(i);
        }

        stack.clear();

        // Calculate sum of subarray minimums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] > nums[i])) {

                int index = stack.pop();

                int left = stack.isEmpty()
                        ? index + 1
                        : index - stack.peek();

                int right = i - index;

                sumMin += (long) nums[index] * left * right;
            }

            stack.push(i);
        }

        return sumMax - sumMin;
    }
}
```

## Complexity analysis

- **Time Complexity:** O(n) – Each index is pushed and popped at most once in each traversal.
- **Space Complexity:** O(n) – Stack stores indices.

## Dry run

**Input:**

`nums = [1, 2, 3]`

All subarrays and their ranges:

| Subarray | Maximum | Minimum | Range |
|---|---:|---:|---:|
| [1] | 1 | 1 | 0 |
| [2] | 2 | 2 | 0 |
| [3] | 3 | 3 | 0 |
| [1,2] | 2 | 1 | 1 |
| [2,3] | 3 | 2 | 1 |
| [1,2,3] | 3 | 1 | 2 |

Sum of maximums:

`1 + 2 + 3 + 2 + 3 + 3 = 14`

Sum of minimums:

`1 + 2 + 3 + 1 + 2 + 1 = 10`

Final calculation:

`14 - 10 = 4`

**Final output:**

`4`

## Key learning

- Subarray range = maximum - minimum.
- Calculate the sum of all subarray maximums separately.
- Calculate the sum of all subarray minimums separately.
- Use monotonic stacks to find contribution boundaries.
- Multiply each element by the number of subarrays in which it acts as the maximum or minimum.
- Use `long` to avoid integer overflow.
