Q7. Employee Free Time

LeetCode: "759. Employee Free Time" (https://leetcode.com/problems/employee-free-time/)
Pattern: Merge Intervals
Difficulty: Hard
Language: Java

Approach: Merge Intervals

We are given multiple employees' working schedules. We need to find the common free time when all employees are available.

1. Collect all employees' working intervals into one list.
2. Sort all intervals by their starting time.
3. Merge overlapping or continuous working intervals.
4. The gaps between merged intervals represent common free time.

Java Solution

import java.util.*;

class Solution {
    public List<Interval> employeeFreeTime(
        List<List<Interval>> schedule) {

        List<Interval> intervals = new ArrayList<>();

        // Step 1: Collect all working intervals
        for (List<Interval> employee : schedule) {
            intervals.addAll(employee);
        }

        // Step 2: Sort by starting time
        intervals.sort((a, b) ->
            Integer.compare(a.start, b.start));

        List<Interval> result = new ArrayList<>();

        if (intervals.isEmpty()) {
            return result;
        }

        // Step 3: Merge overlapping intervals
        int lastEnd = intervals.get(0).end;

        for (int i = 1; i < intervals.size(); i++) {

            Interval current = intervals.get(i);

            if (current.start > lastEnd) {
                // Gap represents common free time
                result.add(new Interval(lastEnd, current.start));
                lastEnd = current.end;
            } else {
                lastEnd = Math.max(lastEnd, current.end);
            }
        }

        return result;
    }
}

Example

Input:

schedule = [
    [[1,2],[5,6]],
    [[1,3]],
    [[4,10]]
]

After collecting and sorting:

[1,2], [1,3], [4,10], [5,6]

Merged working intervals:

[1,3], [4,10]

Gap between them:

[3,4]

Output:

[[3,4]]

Complexity Analysis

Let "N" be the total number of working intervals across all employees.

- Time Complexity: O(N log N) — sorting all intervals.
- Space Complexity: O(N) — storing the flattened intervals and result.

Key Learning

- Combine intervals from multiple employees.
- Sort by starting time.
- Merge overlapping working intervals.
- Gaps between merged intervals represent common free time.
- Use "Math.max()" to maintain the farthest ending time.

Important: LeetCode provides the "Interval" class for this problem. Do not create another "Interval" class when submitting.

Status: Mark complete once accepted on LeetCode.
