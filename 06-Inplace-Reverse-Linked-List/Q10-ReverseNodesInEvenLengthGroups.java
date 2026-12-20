# Q10 - Reverse Nodes in Even Length Groups

**LeetCode:** [2074 - Reverse Nodes in Even Length Groups](https://leetcode.com/problems/reverse-nodes-in-even-length-groups/)

**Difficulty:** Medium

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public ListNode reverseEvenLengthGroups(ListNode head) {

        ListNode prevGroup = head;
        int groupSize = 2;

        while (prevGroup.next != null) {

            // Count actual nodes in this group
            ListNode current = prevGroup.next;
            int count = 0;

            while (current != null && count < groupSize) {
                current = current.next;
                count++;
            }

            // Reverse only even-length groups
            if (count % 2 == 0) {

                ListNode groupStart = prevGroup.next;
                ListNode groupNext = current;

                ListNode prev = groupNext;
                ListNode curr = groupStart;

                while (curr != groupNext) {
                    ListNode next = curr.next;

                    curr.next = prev;

                    prev = curr;
                    curr = next;
                }

                prevGroup.next = prev;

                // Original first node becomes the group's tail
                prevGroup = groupStart;

            } else {

                // Skip odd-length group
                while (count > 0) {
                    prevGroup = prevGroup.next;
                    count--;
                }
            }

            groupSize++;
        }

        return head;
    }
}
```

## Complexity analysis

- **Time Complexity:** O(n) – Every node is visited a constant number of times.
- **Space Complexity:** O(1) – Reversal is performed in place.

## Dry run

Input:

`1 → 2 → 3 → 4 → 5 → 6 → 7`

| Group | Actual length | Operation |
|---|---:|---|
| `[1]` | 1 | No reversal |
| `[2, 3]` | 2 | Reverse |
| `[4, 5, 6]` | 3 | No reversal |
| `[7]` | 1 | No reversal |

<badge color="success">Output</badge>

`1 → 3 → 2 → 4 → 5 → 6 → 7`

## Key learning

- Expected group size and actual group size are different.
- Always count actual nodes before deciding to reverse.
- Use the node after the group as the initial `prev` pointer.
- The original first node becomes the tail after reversal.

**Status:** Mark complete once accepted on LeetCode.
