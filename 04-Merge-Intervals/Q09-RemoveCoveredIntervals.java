# Q9. Remove Covered Intervals

**LeetCode:** [1288. Remove Covered Intervals](https://leetcode.com/problems/remove-covered-intervals/)  
**Pattern:** Merge Intervals  
**Difficulty:** Medium  
**Language:** Java

## Approach: Sorting + Greedy

An interval `[a,b]` is covered by another interval `[c,d]` if:

`c <= a && b <= d`

We need to return the number of intervals that remain after removing all covered intervals.

1. Sort intervals by starting point in ascending order.
2. If two intervals have the same starting point, sort by ending point in descending order.
3. Track the maximum ending point encountered so far.
4. If the current interval's ending point is less than or equal to the maximum ending point, it is covered.
5. Otherwise, count it and update the maximum ending point.

## Java Solution

```java
import java.util.*;

class Solution {
    public int removeCoveredIntervals(int[][] intervals) {

        // Sort by start ascending, then end descending
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int count = 0;
        int maxEnd = Integer.MIN_VALUE;

        for (int[] interval : intervals) {

            if (interval[1] > maxEnd) {
                count++;
                maxEnd = interval[1];
            }
        }

        return count;
    }
}
```

## Example

**Input:**

```text
intervals = [[1,4],[3,6],[2,8]]
```

After sorting:

```text
[[1,4],[2,8],[3,6]]
```

- `[1,4]` → Keep. `maxEnd = 4`
- `[2,8]` → Keep. `maxEnd = 8`
- `[3,6]` → Remove because it is covered by `[2,8]`

**Output:** `2`

## Complexity Analysis

- **Time Complexity:** O(n log n) — sorting the intervals.
- **Space Complexity:** O(1) auxiliary space, excluding sorting implementation details.

## Key Learning

- Sort by start ascending.
- For equal starts, sort by end descending.
- Track the maximum ending point.
- If `currentEnd <= maxEnd`, the interval is covered.
- Count only intervals that extend beyond the previous maximum end.

**Status:** Mark complete once accepted on LeetCode.
