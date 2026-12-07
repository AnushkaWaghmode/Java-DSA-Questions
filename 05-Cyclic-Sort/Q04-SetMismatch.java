# Q4. Set Mismatch

**LeetCode:** [645. Set Mismatch](https://leetcode.com/problems/set-mismatch/)  
**Pattern:** Cyclic Sort  
**Difficulty:** Easy  
**Language:** Java

## Java Solution

```java
class Solution {
    public int[] findErrorNums(int[] nums) {

        int i = 0;

        // Step 1: Cyclic Sort
        while (i < nums.length) {

            int correctIndex = nums[i] - 1;

            if (nums[i] != nums[correctIndex]) {

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;

            } else {
                i++;
            }
        }

        // Step 2: Find duplicate and missing number
        for (int j = 0; j < nums.length; j++) {

            if (nums[j] != j + 1) {

                return new int[]{
                    nums[j],  // Duplicate
                    j + 1     // Missing
                };
            }
        }

        return new int[]{-1, -1};
    }
}
```

## Example

**Input:**
```text
nums = [1,2,2,4]
```

After cyclic sorting:

```text
[1,2,2,4]
```

Compare expected and actual values:

| Index | Expected | Actual |
|---|---:|---:|
| 0 | 1 | 1 |
| 1 | 2 | 2 |
| 2 | 3 | 2 |
| 3 | 4 | 4 |

At index `2`:
- Expected number = `3`
- Actual number = `2`

Therefore:
- Duplicate = `2`
- Missing = `3`

**Output:**
```text
[2,3]
```

## Complexity Analysis

- **Time Complexity:** O(n) — cyclic sorting and one final traversal.
- **Space Complexity:** O(1) — in-place modification.

## Key Learning

- Correct index = `number - 1`.
- Duplicate numbers prevent another number from reaching its correct position.
- After cyclic sort, `nums[i] != i + 1` identifies the mismatch.
- Return `[nums[i], i + 1]` in that order.

**Status:** Mark complete once accepted on LeetCode.
