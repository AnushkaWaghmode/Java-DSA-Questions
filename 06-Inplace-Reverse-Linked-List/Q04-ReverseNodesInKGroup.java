# Q4 - Reverse Nodes in k-Group

**LeetCode:** [25 - Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/)

**Difficulty:** Hard

**Pattern:** In-place / Reverse Linked List

```java
class Solution {

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {

            // Find the kth node
            ListNode kth = getKthNode(groupPrev, k);

            // Not enough nodes for a complete group
            if (kth == null) {
                break;
            }

            ListNode groupNext = kth.next;

            // Reverse the current group
            ListNode prev = groupNext;
            ListNode current = groupPrev.next;

            while (current != groupNext) {

                ListNode next = current.next;

                current.next = prev;
                prev = current;
                current = next;
            }

            // Connect the reversed group
            ListNode oldGroupStart = groupPrev.next;

            groupPrev.next = kth;

            // Move to the next group
            groupPrev = oldGroupStart;
        }

        return dummy.next;
    }

    private ListNode getKthNode(ListNode current, int k) {

        while (current != null && k > 0) {
            current = current.next;
            k--;
        }

        return current;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – Every node is visited a constant number of times.
- **Space Complexity:** O(1) – Reversal uses only pointers.

## Key Learning

- Always verify that a complete group of `k` nodes exists before reversing.
- `groupNext` marks the boundary after the current group.
- Initialize `prev = groupNext` to reconnect the reversed group automatically.
- The original first node becomes the last node of the reversed group.

**Status:** Mark complete once accepted on LeetCode.
