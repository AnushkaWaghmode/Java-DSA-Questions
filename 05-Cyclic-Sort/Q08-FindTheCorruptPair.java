# Q8. Find the Corrupt Pair

**Platform:** Curated Practice  
**Pattern:** Cyclic Sort  
**Difficulty:** Easy  
**Language:** Java

## Java Solution

```java
class Solution {
    public int[] findCorruptPair(int[] nums) {

        int i = 0;
        int n = nums.length;

        // Step 1: Cyclic Sort
        while (i < n) {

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
        for (int j = 0; j < n; j++) {

            if (nums[j] != j + 1) {

                return new int[]{
                    nums[j],
                    j + 1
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
nums = [1, 2, 2, 4]
```

After cyclic sorting:

```text
[1, 2, 2, 4]
```

At index `2`:
- Expected number = `3`
- Actual number = `2`

Therefore:
- Duplicate = `2`
- Missing = `3`

**Output:**
```text
[2, 3]
```

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning

- Correct index = `number - 1`.
- A duplicate prevents the missing number from reaching its correct index.
- `nums[i] != i + 1` identifies the corrupt position.
- Return `[duplicate, missing]` in that order.

**Status:** Mark complete after testing.
