# Q10. My Calendar I

**LeetCode:** [729. My Calendar I](https://leetcode.com/problems/my-calendar-i/)  
**Pattern:** Merge Intervals  
**Difficulty:** Medium  
**Language:** Java

## Approach: Interval Overlap Detection

We need to implement a calendar that allows booking events without overlapping existing events.

Each event is represented as `[start, end)`.

Two events overlap when:

`start < existingEnd && end > existingStart`

If an overlap exists, return `false`. Otherwise, add the new event and return `true`.

1. Maintain a list of booked intervals.
2. For every new booking, compare it with existing bookings.
3. If any interval overlaps, reject the booking.
4. Otherwise, add the new interval to the calendar.

## Java Solution

```java
import java.util.*;

class MyCalendar {

    private List<int[]> bookings;

    public MyCalendar() {
        bookings = new ArrayList<>();
    }

    public boolean book(int start, int end) {

        for (int[] interval : bookings) {

            // Check whether intervals overlap
            if (start < interval[1] && end > interval[0]) {
                return false;
            }
        }

        // No overlap, accept the booking
        bookings.add(new int[]{start, end});

        return true;
    }
}
```

## Example

**Input:**

```text
MyCalendar calendar = new MyCalendar();

calendar.book(10, 20);
calendar.book(15, 25);
calendar.book(20, 30);
```

**Output:**

```text
true
false
true
```

**Explanation:**

- `[10,20)` → Accepted.
- `[15,25)` → Rejected because it overlaps with `[10,20)`.
- `[20,30)` → Accepted because the previous event ends exactly when this one starts.

## Complexity Analysis

Let `n` be the number of previously accepted bookings.

- **Time Complexity:** O(n) per `book()` call.
- **Space Complexity:** O(n) for storing bookings.

## Key Learning

- Use interval overlap detection.
- The overlap condition is `start < existingEnd && end > existingStart`.
- My Calendar uses half-open intervals `[start, end)`.
- Adjacent intervals are allowed because they do not overlap.
- Only add a booking when no overlap exists.

**Status:** Mark complete once accepted on LeetCode.
