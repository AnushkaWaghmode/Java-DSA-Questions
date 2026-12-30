Q2 - Shortest Subarray with Sum at Least K

LeetCode: "862 - Shortest Subarray with Sum at Least K" (https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/)

Difficulty: Hard

Pattern: Monotonic Queue / Deque

import java.util.*;

class Solution {
    public int shortestSubarray(int[] nums, int k) {

        int n = nums.length;

        long[] prefix = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> deque = new ArrayDeque<>();

        int minLength = n + 1;

        for (int i = 0; i <= n; i++) {

            // Check if current prefix sum gives a valid subarray
            while (!deque.isEmpty() &&
                   prefix[i] - prefix[deque.peekFirst()] >= k) {

                minLength = Math.min(
                    minLength,
                    i - deque.pollFirst()
                );
            }

            // Maintain increasing prefix sums
            while (!deque.isEmpty() &&
                   prefix[deque.peekLast()] >= prefix[i]) {

                deque.pollLast();
            }

            deque.offerLast(i);
        }

        return minLength == n + 1 ? -1 : minLength;
    }
}

Complexity analysis

- Time Complexity: O(n) – Every prefix sum index is added and removed from the deque at most once.
- Space Complexity: O(n) – Prefix sum array and deque store up to n + 1 elements.

Dry run

Input:

"nums = [2, -1, 2]"

"k = 3"

Prefix sums:

"[0, 2, 1, 3]"

Index| Prefix sum| Operation| Minimum length
0| 0| Add index 0| Not found
1| 2| Add index 1| Not found
2| 1| Remove index 1, add index 2| Not found
3| 3| Valid subarray from index 0| 3

Final output:

"3"

Key learning

- Use prefix sums to calculate subarray sums efficiently.
- A monotonic increasing deque maintains indices with increasing prefix sums.
- Remove indices from the front when a valid subarray is found.
- Remove indices from the back when a smaller or equal prefix sum appears.
- Negative numbers are allowed, so a normal sliding window is not sufficient.
- Use "long" for prefix sums to avoid integer overflow.
