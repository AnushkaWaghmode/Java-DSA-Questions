# Q3. Find the Duplicate Number

**LeetCode:** [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/)  
**Pattern:** Cyclic Sort  
**Difficulty:** Medium  
**Language:** Java

## Java Solution — Cyclic Sort

```java
class Solution {
    public int findDuplicate(int[] nums) {

        int i = 0;

        while (i < nums.length) {

            int correctIndex = nums[i] - 1;

            if (nums[i] != nums[correctIndex]) {

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;

            } else {

                if (i != correctIndex) {
                    return nums[i];
                }

                i++;
            }
        }

        return -1;
    }
}
```

## Example

**Input:**
```text
nums = [1,3,4,2,2]
```

After cyclic sorting:

```text
[1,2,3,4,2]
```

At index `4`, the expected number is `5`, but the actual number is `2`.

The number `2` is already at its correct index, so it is the duplicate.

**Output:**
```text
2
```

## Complexity Analysis

- **Time Complexity:** O(n) — each successful swap places a number into its correct position.
- **Space Complexity:** O(1) — sorting is performed in-place.

## Key Learning

- Correct index = `number - 1`.
- If the current number differs from the number at its correct index, swap.
- If both positions contain the same number, a duplicate is found.
- The check `i != correctIndex` distinguishes a duplicate from a correctly placed number.

**Status:** Mark complete once accepted on LeetCode.
