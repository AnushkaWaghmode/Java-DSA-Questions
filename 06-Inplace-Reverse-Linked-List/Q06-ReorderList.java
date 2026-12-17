# Q6 - Reorder List

**LeetCode:** [143 - Reorder List](https://leetcode.com/problems/reorder-list/)

**Difficulty:** Medium

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public void reorderList(ListNode head) {

        if (head == null || head.next == null) {
            return;
        }

        // Step 1: Find the middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Split and reverse the second half
        ListNode second = slow.next;
        slow.next = null;

        ListNode prev = null;
        ListNode current = second;

        while (current != null) {
            ListNode next = current.next;

            current.next = prev;

            prev = current;
            current = next;
        }

        second = prev;

        // Step 3: Merge both halves alternately
        ListNode first = head;

        while (second != null) {

            ListNode firstNext = first.next;
            ListNode secondNext = second.next;

            first.next = second;
            second.next = firstNext;

            first = firstNext;
            second = secondNext;
        }
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – Finding the middle, reversing and merging each take linear time.
- **Space Complexity:** O(1) – Only pointers are used.

## Dry run

Input: `1 → 2 → 3 → 4 → 5`

**Step 1 – Find middle**

```text
First half:  1 → 2 → 3
Second half: 4 → 5
```

**Step 2 – Reverse second half**

```text
First half:  1 → 2 → 3
Second half: 5 → 4
```

**Step 3 – Merge alternately**

```text
1 → 5 → 2 → 4 → 3
```

<badge color="success">Final output</badge>

`1 → 5 → 2 → 4 → 3`

## Key Learning

- Slow and fast pointers help find the middle.
- Reverse the second half to access nodes from the end.
- Merge two lists by alternating their nodes.
- Disconnect the first half before reversing to avoid cycles.

**Important:** This problem combines three techniques: middle finding, reversal, and merging. Mastering this combination is useful for several linked-list interview problems.

**Status:** Mark complete once accepted on LeetCode.
