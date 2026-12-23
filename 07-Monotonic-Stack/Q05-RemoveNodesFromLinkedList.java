# Q5 - Remove Nodes From Linked List

**LeetCode:** [2487 - Remove Nodes From Linked List](https://leetcode.com/problems/remove-nodes-from-linked-list/)

**Difficulty:** Medium

**Pattern:** Monotonic Stack

```java
import java.util.*;

class Solution {
    public ListNode removeNodes(ListNode head) {

        Stack<ListNode> stack = new Stack<>();

        ListNode current = head;

        // Build monotonic decreasing stack
        while (current != null) {

            while (!stack.isEmpty() &&
                   stack.peek().val < current.val) {

                stack.pop();
            }

            stack.push(current);
            current = current.next;
        }

        // Reconnect remaining nodes
        ListNode newHead = null;
        ListNode prev = null;

        while (!stack.isEmpty()) {

            ListNode node = stack.remove(0);

            if (newHead == null) {
                newHead = node;
            } else {
                prev.next = node;
            }

            prev = node;
        }

        if (prev != null) {
            prev.next = null;
        }

        return newHead;
    }
}
```

## Complexity analysis

- **Time Complexity:** O(n) – Each node is pushed and popped at most once. Reconnecting the remaining nodes takes O(n).
- **Space Complexity:** O(n) – Stack stores the remaining nodes.

## Dry run

Input:

`5 → 2 → 13 → 3 → 8`

| Current node | Stack after processing |
|---:|---|
| 5 | [5] |
| 2 | [5, 2] |
| 13 | [13] |
| 3 | [13, 3] |
| 8 | [13, 8] |

<badge color="success">Final output</badge>

`13 → 8`

## Key learning

- A monotonic decreasing stack removes smaller elements when a larger element appears.
- Strictly greater means use `<`, not `<=`.
- The stack preserves the order of surviving nodes.
- Reconnect the surviving nodes to form the final linked list.

**Status:** Mark complete once accepted on LeetCode.
