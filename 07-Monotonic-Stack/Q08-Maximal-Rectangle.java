# Q8 - Maximal Rectangle

**LeetCode:** [85 - Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/)

**Difficulty:** Hard

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public int maximalRectangle(char[][] matrix) {

        if (matrix == null || matrix.length == 0) {
            return 0;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] heights = new int[cols];
        int maxArea = 0;

        for (int i = 0; i < rows; i++) {

            // Build histogram heights for each row
            for (int j = 0; j < cols; j++) {

                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            // Calculate largest rectangle in current histogram
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }

        return maxArea;
    }

    private int largestRectangleArea(int[] heights) {

        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;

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
```

## Complexity analysis

- **Time Complexity:** O(rows × cols) – Each matrix cell is processed once, and each histogram index is pushed and popped at most once per row.
- **Space Complexity:** O(cols) – The heights array and monotonic stack store at most one entry per column.

## Dry run

**Input:**

```text
matrix = [
  ["1","0","1","0","0"],
  ["1","0","1","1","1"],
  ["1","1","1","1","1"],
  ["1","0","0","1","0"]
]
```

Histogram heights after processing each row:

| Row | Heights | Largest rectangle |
|---|---|---:|
| 1 | [1,0,1,0,0] | 1 |
| 2 | [2,0,2,1,1] | 3 |
| 3 | [3,1,3,2,2] | 6 |
| 4 | [4,0,0,3,0] | 4 |

**Final output:**

`6`

## Key learning

- Convert each matrix row into histogram heights.
- Consecutive `1`s increase the height.
- A `0` resets the height to zero.
- Apply the Largest Rectangle in Histogram algorithm to every row.
- Keep track of the maximum area across all rows.
