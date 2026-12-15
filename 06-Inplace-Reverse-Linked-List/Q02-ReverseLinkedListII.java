# Q2 - Reverse Linked List II

**LeetCode:** [92 - Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)

**Difficulty:** Medium

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        // Move to the node before position left
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        ListNode current = prev.next;

        // Move nodes to the front of the reversing section
        for (int i = 0; i < right - left; i++) {

            ListNode next = current.next;

            current.next = next.next;

            next.next = prev.next;

            prev.next = next;
        }

        return dummy.next;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – We traverse the list to reach the required positions.
- **Space Complexity:** O(1) – Reversal happens in place.

## Key Learning

- A dummy node simplifies edge cases when reversing from position 1.
- `prev` stays fixed before the reversed section.
- We repeatedly move the next node to the beginning of the section.
- This technique is called **head insertion**.

**Status:** Mark complete once accepted on LeetCode.
