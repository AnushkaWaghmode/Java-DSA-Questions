# Q1 - Next Greater Element I

**LeetCode:** [496 - Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/)

**Difficulty:** Easy

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> stack = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();

        // Process nums2
        for (int num : nums2) {

            // Resolve smaller elements
            while (!stack.isEmpty() && num > stack.peek()) {

                map.put(stack.pop(), num);
            }

            stack.push(num);
        }

        // Remaining elements have no greater element
        while (!stack.isEmpty()) {
            map.put(stack.pop(), -1);
        }

        // Build answer for nums1
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.get(nums1[i]);
        }

        return result;
    }
}
```

## Dry run

Input: `nums2 = [1, 3, 4, 2]`

| Current | Stack before | Operation |
|---|---|---|
| 1 | Empty | Push 1 |
| 3 | [1] | Pop 1, map 1 → 3, push 3 |
| 4 | [3] | Pop 3, map 3 → 4, push 4 |
| 2 | [4] | Push 2 |
| End | [4, 2] | Both map to -1 |

Final mapping:

```text
1 → 3
3 → 4
4 → -1
2 → -1
```

For `nums1 = [4, 1, 2]`:

```text
Output = [-1, 3, -1]
```

## Complexity analysis

- **Time Complexity:** O(n + m), where n = nums2.length and m = nums1.length.
- **Space Complexity:** O(n) for the stack and HashMap.

## Key learning

- A monotonic decreasing stack keeps elements in decreasing order from bottom to top.
- When a larger element arrives, it resolves smaller elements waiting in the stack.
- HashMap stores the next greater element for quick lookup.
- Each element is pushed and popped at most once.

**Remember:** The stack stores elements whose next greater element has not yet been found.

**Status:** Mark complete once accepted on LeetCode.
