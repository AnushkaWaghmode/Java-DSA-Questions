# Q6. Find All Duplicates in an Array

**LeetCode:** [442. Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/)  
**Pattern:** Cyclic Sort  
**Difficulty:** Medium  
**Language:** Java

## Java Solution

```java
import java.util.*;

class Solution {
    public List<Integer> findDuplicates(int[] nums) {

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

        // Step 2: Find duplicates
        List<Integer> result = new ArrayList<>();

        for (int j = 0; j < nums.length; j++) {

            if (nums[j] != j + 1) {
                result.add(nums[j]);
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

After cyclic sorting:

```text
[1,2,3,4,3,2,7,8]
```

Compare expected and actual values:

| Index | Expected | Actual |
|---|---:|---:|
| 0 | 1 | 1 |
| 1 | 2 | 2 |
| 2 | 3 | 3 |
| 3 | 4 | 4 |
| 4 | 5 | 3 |
| 5 | 6 | 2
