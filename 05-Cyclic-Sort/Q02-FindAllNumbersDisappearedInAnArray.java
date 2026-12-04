# Q2. Find All Numbers Disappeared in an Array

**LeetCode:** [448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)  
**Pattern:** Cyclic Sort  
**Difficulty:** Easy  
**Language:** Java

## Java Solution

```java
import java.util.*;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        int i = 0;

        // Step 1: Place numbers at their correct indices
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

        // Step 2: Find missing numbers
        List<Integer> result = new ArrayList<>();

        for (int j = 0; j < nums.length; j++) {

            if (nums[j] != j + 1) {
                result.add(j + 1);
            }
        }

        return result;
    }
}
```

## Example

**Input:**
```text
nums = [4,3,2,7,8,2,3,1]
```

After cyclic sort:

```text
[1,2,3,4,3,2,7,8]
```

Compare each index with its expected value:

| Index | Expected | Actual |
|---|---:|---:|
| 0 | 1 | 1 |
| 1 | 2 | 2 |
| 2 | 3 | 3 |
| 3 | 4 | 4 |
| 4 | 5 | 3 |
| 5 | 6 | 2 |
| 6 | 7 | 7 |
| 7 | 8 | 8 |

Missing numbers: `5, 6`

**Output:**
```text
[5,6]
```

## Complexity Analysis

- **Time Complexity:** O(n) — each number is placed at its correct index at most once.
- **Space Complexity:** O(1) auxiliary space, excluding the output list.

## Key Learning

- For numbers from `1` to `n`, the correct index is `number - 1`.
- Duplicate numbers must not be swapped repeatedly.
- `nums[i] != nums[correctIndex]` prevents infinite swapping.
- After sorting, `nums[i] != i + 1` identifies a missing number.

**Status:** Mark complete once accepted on LeetCode.
