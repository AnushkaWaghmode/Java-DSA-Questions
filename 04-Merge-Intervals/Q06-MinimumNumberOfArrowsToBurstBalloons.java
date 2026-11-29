# Q6. Minimum Number of Arrows to Burst Balloons

**LeetCode:** [452. Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/)  
**Pattern:** Merge Intervals  
**Difficulty:** Medium  
**Language:** Java

## Approach: Greedy

Each balloon is represented by an interval `[start, end]`.

An arrow shot at position `x` bursts every balloon whose interval contains `x`.

We need to find the minimum number of arrows required to burst all balloons.

1. Sort balloons by their ending position.
2. Shoot the first arrow at the ending position of the first balloon.
3. Check the next balloon:
   - If its starting position is less than or equal to the arrow position, the same arrow bursts it.
   - Otherwise, shoot another arrow at its ending position.
4. Continue until all balloons are covered.

## Java Solution

```java
import java.util.*;

class Solution {
    public int findMinArrowShots(int[][] points) {

        if (points.length == 0) {
            return 0;
        }

        Arrays.sort(points, (a, b) ->
            Integer.compare(a[1], b[1]));

        int arrows = 1;
        int arrowPosition = points[0][1];

        for (int i = 1; i < points.length; i++) {

            if (points[i][0] > arrowPosition) {
                arrows++;
                arrowPosition = points[i][1];
            }
        }

        return arrows;
    }
}
```

## Example

**Input:**
```text
points = [[10,16],[2,8],[1,6],[7,12]]
```

After sorting by ending position:

```text
[[1,6],[2,8],[7,12],[10,16]]
```

- Shoot the first arrow at position `6`. It bursts `[1,6]` and `[2,8]`.
- Shoot the second arrow at position `12`. It bursts `[7,12]` and `[10,16]`.

**Output:** `2`

## Complexity Analysis

- **Time Complexity:** O(n log n) — sorting the intervals.
- **Space Complexity:** O(1) auxiliary space, excluding sorting implementation details.

## Key Learning

- Sort intervals by their ending positions.
- Select the earliest ending position for the arrow.
- If `currentStart <= arrowPosition`, the current balloon is already burst.
- If `currentStart > arrowPosition`, another arrow is required.

**Important:** Use `Integer.compare(a[1], b[1])` instead of subtraction to avoid integer overflow.

**Status:** Mark complete once accepted on LeetCode.
