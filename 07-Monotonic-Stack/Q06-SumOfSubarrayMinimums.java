# Q6 - Sum of Subarray Minimums

**LeetCode:** [907 - Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/)

**Difficulty:** Medium

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        int MOD = 1_000_000_007;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> stack = new Stack<>();

        // Previous Less Element
        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                   arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }

            left[i] = stack.isEmpty()
                    ? i + 1
                    : i - stack.peek();

            stack.push(i);
        }

        stack.clear();

        // Next Less or Equal Element
        for (int i = n - 1; i >= 0; i--) {

            while (!stack.isEmpty() &&
                   arr[stack.peek()] > arr[i]) {
                stack.pop();
            }

            right[i] = stack.isEmpty()
                    ? n - i
                    : stack.peek() - i;

            stack.push(i);
        }

        // Calculate contributions
        long result = 0;

        for (int i = 0; i < n; i++) {

            long contribution = (long) arr[i]
                    * left[i] % MOD
                    * right[i] % MOD;

            result = (result + contribution) % MOD;
        }

        return (int) result;
    }
}
```
