Q9 - Trapping Rain Water

LeetCode: "42 - Trapping Rain Water" (https://leetcode.com/problems/trapping-rain-water/)

Difficulty: Hard

Pattern: Monotonic Stack

import java.util.*;

class Solution {
    public int trap(int[] height) {

        Stack<Integer> stack = new Stack<>();
        int water = 0;

        for (int i = 0; i < height.length; i++) {

            while (!stack.isEmpty() &&
                   height[i] > height[stack.peek()]) {

                int top = stack.pop();

                if (stack.isEmpty()) {
                    break;
                }

                int left = stack.peek();

                int width = i - left - 1;

                int boundedHeight =
                    Math.min(height[left], height[i]) - height[top];

                water += width * boundedHeight;
            }

            stack.push(i);
        }

        return water;
    }
}

Complexity analysis

- Time Complexity: O(n) – Each index is pushed and popped at most once.
- Space Complexity: O(n) – Stack stores indices of the bars.

Dry run

Input:

"height = [4,2,0,3,2,5]"

Current index| Height| Operation| Water added
0| 4| Push index 0| 0
1| 2| Push index 1| 0
2| 0| Push index 2| 0
3| 3| Pop 0, calculate water| 2
4| 2| Push index 4| 2
5| 5| Pop 2, calculate water| 5
5| 5| Pop 3, calculate water| 6
5| 5| Process remaining stack| 9

Final output:

"9"

Key learning

- Use a monotonic decreasing stack to store bar indices.
- When a taller bar appears, calculate trapped water between the left and right boundaries.
- The water height depends on the shorter boundary.
- The width is the distance between boundaries minus one.
- Each index is pushed and popped at most once.