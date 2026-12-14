# Q1 - Reverse Linked List

**LeetCode:** [206 - Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)

**Difficulty:** Easy

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode current = head;

        while (current != null) {

            ListNode next = current.next;

            current.next = prev;

            prev = current;
            current = next;
        }

        return prev;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – Each node is visited once.
- **Space Complexity:** O(1) – Only three pointers are used.

## Key Learning

- `next` preserves the remaining list before changing a link.
- `current.next = prev` reverses the direction of the link.
- `prev` becomes the new head after the loop.

**Status:** Mark complete once accepted on LeetCode.
