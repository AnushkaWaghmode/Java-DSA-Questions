# Q3 - Swap Nodes in Pairs

**LeetCode:** [24 - Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/)

**Difficulty:** Medium

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public ListNode swapPairs(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {

            ListNode first = prev.next;
            ListNode second = first.next;

            // Swap the pair
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move to the next pair
            prev = first;
        }

        return dummy.next;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – Each node is processed once.
- **Space Complexity:** O(1) – Only pointers are used.

## Key Learning

- Use a dummy node to handle swapping from the head.
- Always save the two nodes before changing their connections.
- Update all three links carefully.
- An unpaired last node remains unchanged.

**Status:** Mark complete once accepted on LeetCode.
