Q7 - Largest Rectangle in Histogram

LeetCode: "84 - Largest Rectangle in Histogram" (https://leetcode.com/problems/largest-rectangle-in-histogram/)

Difficulty: Hard

Pattern: Monotonic Stack

import java.util.*;

class Solution {
    public int largestRectangleArea(int[] heights) {

        int n = heights.length;
        Stack<Integer> stack = new Stack<>();

        int maxArea = 0;

        // Find the largest rectangle
        for (int i = 0; i <= n; i++) {

            int currentHeight = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() &&
                   heights[stack.peek()] > currentHeight) {

                int height = heights[stack.pop()];

                int width;

                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }

                int area = height * width;

                maxArea = Math.max(maxArea, area);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return maxArea;
    }
}

Complexity analysis

- Time Complexity: O(n) – Each index is pushed and popped at most once.
- Space Complexity: O(n) – Stack stores histogram indices.

Dry run

Input:

"heights = [2, 1, 5, 6, 2, 3]"

Current height| Operation| Maximum area
2| Push index 0| 0
1| Pop 2 → area = 2| 2
5| Push index 2| 2
6| Push index 3| 2
2| Pop 6 → area = 6| 6
2| Pop 5 → area = 10| 10
3| Push index 5| 10
0 (end)| Process remaining bars| 10

Final output:

"10"

Key learning

- A monotonic increasing stack helps find the nearest smaller elements.
- Store indices instead of heights to calculate rectangle width.
- When a smaller height appears, calculate the area of the popped bar.
- A virtual "0" at the end processes all remaining bars.
