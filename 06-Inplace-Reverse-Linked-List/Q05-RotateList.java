# Q5 - Rotate List

**LeetCode:** [61 - Rotate List](https://leetcode.com/problems/rotate-list/)

**Difficulty:** Medium

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Find length and tail
        int length = 1;
        ListNode tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Calculate effective rotations
        int rotations = k % length;

        if (rotations == 0) {
            return head;
        }

        // Make the list circular
        tail.next = head;

        // Find the new tail
        int stepsToNewTail = length - rotations;

        ListNode newTail = head;

        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        // Break the circle
        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – Finding the length and new tail requires traversing the list.
- **Space Complexity:** O(1) – Only pointers and variables are used.

## Dry run

Input: `1 → 2 → 3 → 4 → 5`, `k = 2`

1. Length = 5
2. Rotations = `2 % 5 = 2`
3. Connect tail to head:

   `1 → 2 → 3 → 4 → 5 → 1 ...`

4. New tail position = `5 - 2 = 3`, so node `3`.
5. Break the link after node `3`.

<badge color="success">Final output</badge>

`4 → 5 → 1 → 2 → 3`

## Key Learning

- `k % length` avoids unnecessary rotations.
- A circular linked list makes rotation easier.
- The new tail is at position `length - rotations`.
- Always break the circular link before returning.

**Status:** Mark complete once accepted on LeetCode.
