# Q7 - Palindrome Linked List

**LeetCode:** [234 - Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)

**Difficulty:** Easy

**Pattern:** In-place / Reverse Linked List

```java
class Solution {
    public boolean isPalindrome(ListNode head) {

        if (head == null || head.next == null) {
            return true;
        }

        // Step 1: Find the middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half
        ListNode second = reverse(slow.next);

        // Step 3: Compare both halves
        ListNode first = head;
        ListNode temp = second;

        while (temp != null) {

            if (first.val != temp.val) {
                return false;
            }

            first = first.next;
            temp = temp.next;
        }

        return true;
    }

    private ListNode reverse(ListNode head) {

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

- **Time Complexity:** O(n) – Finding the middle, reversing and comparing take linear time.
- **Space Complexity:** O(1) – No additional data structure is used.

## Dry run

Input:

`1 → 2 → 2 → 1`

**Step 1 – Find middle**

`1 → 2 | 2 → 1`

**Step 2 – Reverse second half**

`1 → 2 | 1 → 2`

**Step 3 – Compare**

| First half | Second half | Match |
|---|---|---|
| 1 | 1 | <badge color="success">Yes</badge> |
| 2 | 2 | <badge color="success">Yes</badge> |

Output: `true`

## Key Learning

- Slow and fast pointers find the middle.
- Reverse the second half instead of using an extra array or stack.
- Compare corresponding node values.
- This solution uses constant auxiliary space.

**Interview note:** This implementation leaves the second half reversed after comparison. If the original list must be preserved, reverse it again before returning.

**Status:** Mark complete once accepted on LeetCode.
