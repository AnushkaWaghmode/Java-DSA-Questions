Q1 - Sliding Window Maximum

LeetCode: "239 - Sliding Window Maximum" (https://leetcode.com/problems/sliding-window-maximum/)

Difficulty: Hard

Pattern: Monotonic Queue / Deque

import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Remove indices outside the current window
            while (!deque.isEmpty() &&
                   deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            // Add current index
            deque.offerLast(i);

            // Store maximum once the first window is complete
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }
}

Complexity analysis

- Time Complexity: O(n) – Every index is added and removed from the deque at most once.
- Space Complexity: O(k) – The deque stores at most k indices, excluding the output array.

Dry run

Input:

"nums = [1,3,-1,-3,5,3,6,7]"

"k = 3"

Window| Deque maximum| Result
[1, 3, -1]| 3| 3
[3, -1, -3]| 3| 3
[-1, -3, 5]| 5| 5
[-3, 5, 3]| 5| 5
[5, 3, 6]| 6| 6
[3, 6, 7]| 7| 7

Final output:

"[3, 3, 5, 5, 6, 7]"

Key learning

- Use a decreasing deque to maintain potential maximum elements.
- Store indices instead of values to track window boundaries.
- Remove expired indices from the front.
- Remove smaller elements from the back because they cannot become the maximum while a larger newer element remains.
- The front of the deque always contains the maximum element of the current window.
