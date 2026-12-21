# Q2 - Next Greater Element II

**LeetCode:** [503 - Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/)

**Difficulty:** Medium

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public int[] nextGreaterElements(int[] nums) {

        int n = nums.length;

        int[] result = new int[n];
        Arrays.fill(result, -1);

        Stack<Integer> stack = new Stack<>();

        // Traverse the circular array twice
        for (int i = 2 * n - 1; i >= 0; i--) {

            int index = i % n;

            // Remove smaller or equal elements
            while (!stack.isEmpty() &&
                   stack.peek() <= nums[index]) {

                stack.pop();
            }

            // Record answer during actual traversal
            if (i < n) {
                if (!stack.isEmpty()) {
                    result[index] = stack.peek();
                }
            }

            stack.push(nums[index]);
        }

        return result;
    }
}
```

## Dry run

Input:

```text
nums = [1, 2, 1]
```

We conceptually process:

```text
[1, 2, 1, 1, 2, 1]
```

The second traversal allows elements to find greater values after wrapping around.

| Element index | Value | Next greater |
|---:|---:|---:|
| 0 | 1 | 2 |
| 1 | 2 | -1 |
| 2 | 1 | 2 |

<badge color="success">Output: [2, -1, 2]</badge>

## Complexity analysis

- **Time Complexity:** O(n) – Each element is pushed and popped at most a constant number of times across the doubled traversal.
- **Space Complexity:** O(n) – Result array and stack.

## Key learning

- Circular arrays can be handled using modulo (`i % n`).
- Two traversals simulate circular access.
- Use a monotonic decreasing stack.
- Remove elements that cannot be the next greater element.

### Q1 vs Q2

| Q1 | Q2 |
|---|---|
| Normal array | Circular array |
| One traversal of `nums2` | Two logical traversals |
| HashMap required | Result array directly |

**Status:** Mark complete once accepted on LeetCode.
