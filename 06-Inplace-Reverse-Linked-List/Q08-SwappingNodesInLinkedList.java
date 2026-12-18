# Q8 - Swapping Nodes in a Linked List

**LeetCode:** [1721 - Swapping Nodes in a Linked List](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/)

**Difficulty:** Medium

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public ListNode swapNodes(ListNode head, int k) {

        ListNode first = head;

        // Find kth node from beginning
        for (int i = 1; i < k; i++) {
            first = first.next;
        }

        // Find kth node from end
        ListNode slow = head;
        ListNode fast = first;

        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Swap node values
        int temp = first.val;
        first.val = slow.val;
        slow.val = temp;

        return head;
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n) – We traverse the list once.
- **Space Complexity:** O(1) – Only pointers and one temporary variable are used.

## Dry run

Input: `1 → 2 → 3 → 4 → 5`, `k = 2`

**Step 1:** Find second node from beginning.

`first = 2`

**Step 2:** Move `slow` and `fast` together until `fast` reaches the end.

`slow = 4`

**Step 3:** Swap values.

`2 ↔ 4`

<badge color="success">Final output</badge>

`1 → 4 → 3 → 2 → 5`

## Key Learning

- Use two pointers to find the kth node from the end.
- Start `fast` at the kth node from the beginning.
- Move `slow` and `fast` together.
- This problem swaps **values**, not node connections.

**Important:** Q3 (Swap Nodes in Pairs) changes node links. This problem only swaps node values.

**Status:** Mark complete once accepted on LeetCode.
