# Q1. Missing Number

**LeetCode:** [268. Missing Number](https://leetcode.com/problems/missing-number/)  
**Pattern:** Cyclic Sort  
**Difficulty:** Easy  
**Language:** Java

## Java Solution

```java
class Solution {
    public int missingNumber(int[] nums) {

        int i = 0;

        // Place each number at its correct index
        while (i < nums.length) {

            int correctIndex = nums[i];

            if (nums[i] < nums.length && nums[i] != nums[correctIndex]) {

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;

            } else {
                i++;
            }
        }

        // Find the index where the number is missing
        for (int j = 0; j < nums.length; j++) {

            if (nums[j] != j) {
                return j;
            }
        }

        return nums.length;
    }
}
```

## Example

**Input:**
```text
nums = [3,0,1]
```

After cyclic sort:

```text
[0,1,3]
```

Index comparison:

| Index | Expected | Actual |
|---|---:|---:|
| 0 | 0 | 0 |
| 1 | 1 | 1 |
| 2 | 2 | 3 |

Index `2` contains `3` instead of `2`.

**Output:** `2`

## Complexity Analysis

- **Time Complexity:** O(n) — each number is moved to its correct position at most once.
- **Space Complexity:** O(1) — sorting is done in-place.

## Key Learning

- Use the number itself as its correct index.
- Check `nums[i] < nums.length` before accessing that index.
- Skip a number if it is already correctly placed.
- The first index where `nums[i] != i` is the missing number.
- If every index matches, the missing number is `n`.

**Status:** Mark complete once accepted on LeetCode.
