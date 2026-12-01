# Q8. Interval List Intersections

**LeetCode:** [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/)  
**Pattern:** Merge Intervals  
**Difficulty:** Medium  
**Language:** Java

## Approach: Two Pointers

We are given two sorted lists of non-overlapping intervals. We need to find their intersections.

Two intervals overlap when:

`start = max(start1, start2)`

`end = min(end1, end2)`

If `start <= end`, an intersection exists.

1. Use two pointers, one for each interval list.
2. Calculate the maximum start and minimum end.
3. If `start <= end`, add the intersection to the result.
4. Move the pointer of the interval that ends first.
5. Continue until one list is completely processed.

## Java Solution

```java
import java.util.*;

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

        List<int[]> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < firstList.length && j < secondList.length) {

            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);

            // Check whether an intersection exists
            if (start <= end) {
                result.add(new int[]{start, end});
            }

            // Move the interval that ends first
            if (firstList[i][1] < secondList[j][1]) {
                i++;
            } else {
                j++;
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
```

## Example

**Input:**

```text
firstList  = [[0,2],[5,10],[13,23],[24,25]]
secondList = [[1,5],[8,12],[15,24],[25,26]]
```

Intersections:

- `[0,2]` and `[1,5]` → `[1,2]`
- `[5,10]` and `[1,5]` → `[5,5]`
- `[5,10]` and `[8,12]` → `[8,10]`
- `[13,23]` and `[15,24]` → `[15,23]`
- `[24,25]` and `[15,24]` → `[24,24]`
- `[24,25]` and `[25,26]` → `[25,25]`

**Output:**

```text
[[1,2],[5,5],[8,10],[15,23],[24,24],[25,25]]
```

## Complexity Analysis

Let `n` be the length of `firstList` and `m` be the length of `secondList`.

- **Time Complexity:** O(n + m) — each pointer moves forward through its list at most once.
- **Space Complexity:** O(n + m) — for storing the intersection result.

## Key Learning

- Use two pointers for two sorted interval lists.
- `Math.max()` finds the intersection's starting point.
- `Math.min()` finds the intersection's ending point.
- `start <= end` means an intersection exists.
- Move the pointer whose interval ends first.

**Status:** Mark complete once accepted on LeetCode.
