Q9. Find the First K Missing Positive Numbers

Platform: Curated Practice
Pattern: Cyclic Sort
Difficulty: Medium
Language: Java

Java Solution

import java.util.*;

class Solution {
    public List<Integer> findKMissing(int[] nums, int k) {

        int n = nums.length;
        int i = 0;

        // Step 1: Cyclic Sort
        while (i < n) {

            int correctIndex = nums[i] - 1;

            if (nums[i] > 0 &&
                nums[i] <= n &&
                nums[i] != nums[correctIndex]) {

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;

            } else {
                i++;
            }
        }

        // Step 2: Find missing positive numbers
        List<Integer> result = new ArrayList<>();
        Set<Integer> extraNumbers = new HashSet<>();

        for (int j = 0; j < n && result.size() < k; j++) {

            if (nums[j] != j + 1) {

                result.add(j + 1);
                extraNumbers.add(nums[j]);
            }
        }

        // Step 3: Find remaining missing numbers
        int candidate = n + 1;

        while (result.size() < k) {

            if (!extraNumbers.contains(candidate)) {
                result.add(candidate);
            }

            candidate++;
        }

        return result;
    }
}

Example Walkthrough

Input:

nums = [3, -1, 4, 5, 5]
k = 3

After cyclic sort:

[5, -1, 3, 4, 5]

Missing numbers identified from the first "n" positions:

- Index 0 expects "1" → missing "1"
- Index 1 expects "2" → missing "2"

We still need one more number. Starting from "n + 1 = 6", we find "6".

Output:

[1, 2, 6]

Complexity Analysis

- Time Complexity: O(n + k) expected, including HashSet operations.
- Space Complexity: O(k) for the result and additional-number set, excluding the input array.

Key Learning

- Cyclic Sort places valid positive numbers at their correct indices.
- A mismatch "nums[i] != i + 1" identifies a missing number.
- Numbers greater than "n" may be missing candidates after the array's range.
- A HashSet prevents accidentally adding a number that exists elsewhere in the array.

Status: Mark complete after testing.