# Q5. First Missing Positive

**LeetCode:** [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/)  
**Pattern:** Cyclic Sort  
**Difficulty:** Hard  
**Language:** Java

## Java Solution

```java
class Solution {
    public int firstMissingPositive(int[] nums) {

        int i = 0;
        int n = nums.length;

        // Step 1: Place positive numbers at correct indices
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

        // Step 2: Find the first missing positive number
        for (int j = 0; j < n; j++) {

            if (nums[j] != j + 1) {
                return j + 1;
            }
        }

        return n + 1;
    }
}
```

## Example

**Input:**
```text
nums = [3,4,-1,1]
```

After cyclic sorting:

```text
[1,-1,3,4]
```

Compare the expected and actual values:

| Index | Expected | Actual |
|---|---:|---:|
| 0 | 1 | 1 |
| 1 | 2 | -1 |
| 2 | 3 | 3 |
| 3 | 4 | 4 |

The first mismatch is at index `1`.

Expected number = `2`

**Output:**
```text
2
```

## Complexity Analysis

- **Time Complexity:** O(n) — each valid number is placed at its correct index at most once.
- **Space Complexity:** O(1) — in-place modification.

## Key Learning

- Correct index = `number - 1`.
- Ignore negative numbers and zero.
- Ignore numbers greater than `n`.
- Avoid swapping duplicates repeatedly.
- The first index where `nums[i] != i + 1` gives the answer.
- If all positions are correct, return `n + 1`.

**Status:** Mark complete once accepted on LeetCode.
