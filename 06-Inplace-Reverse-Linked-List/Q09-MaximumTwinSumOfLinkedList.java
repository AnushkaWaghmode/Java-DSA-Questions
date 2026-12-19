Q9 - Maximum Twin Sum of a Linked List

LeetCode: "2130 - Maximum Twin Sum of a Linked List" (https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/)

Difficulty: Medium

Pattern: In-place / Reverse Linked List

class Solution {
    public int pairSum(ListNode head) {

        // Step 1: Find the middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half
        ListNode prev = null;
        ListNode current = slow;

        while (current != null) {
            ListNode next = current.next;

            current.next = prev;

            prev = current;
            current = next;
        }

        // Step 3: Calculate maximum twin sum
        ListNode first = head;
        ListNode second = prev;

        int maxSum = 0;

        while (second != null) {
            int sum = first.val + second.val;

            maxSum = Math.max(maxSum, sum);

            first = first.next;
            second = second.next;
        }

        return maxSum;
    }
}

Complexity Analysis

- Time Complexity: O(n) – Finding the middle, reversing and comparing take linear time.
- Space Complexity: O(1) – Only pointers and variables are used.

Dry run

Input: "5 → 4 → 2 → 1"

Step 1 – Find middle

First half:  5 → 4
Second half: 2 → 1

Step 2 – Reverse second half

First half:  5 → 4
Second half: 1 → 2

Step 3 – Calculate twin sums

Pair| Calculation| Sum
1| 5 + 1| 6
2| 4 + 2| 6

<badge color="success">Output: 6</badge>

Key Learning

- Find the middle using slow and fast pointers.
- Reverse the second half to access twin nodes together.
- Use "Math.max()" to track the maximum sum.
- No array or stack is required.
