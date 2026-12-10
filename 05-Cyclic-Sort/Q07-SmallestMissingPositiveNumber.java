# Q7. Find the Smallest Missing Positive Number

**Platform:** Curated Practice  
**Pattern:** Cyclic Sort  
**Difficulty:** Medium  
**Language:** Java

## Java Solution

```java
class Solution {
    public int smallestMissingPositive(int[] nums) {

        int n = nums.length;
        int i = 0;

        // Step 1: Place numbers at correct indices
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

        // Step 2: Find the first missing positive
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
nums = [7, 8, 9, 11, 12, 1]
```

After cyclic sorting:

```text
[1, 8, 9, 11, 12, 7]
```

The first index doesn't match its expected value at index 1.

Expected = `2`

**Output:**
```text
2
```

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning

- Correct index = `number - 1`.
- Only positive numbers within `[1, n]` can be placed.
- Avoid swapping duplicates repeatedly.
- First mismatch gives the smallest missing positive.
- If all positions match, return `n + 1`.

**Status:** Mark complete after testing.
