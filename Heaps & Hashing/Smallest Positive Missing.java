//https://www.geeksforgeeks.org/problems/smallest-positive-missing-number-1587115621/1
//i used the easy way out using set 
import java.util.*;
class Solution {
    public int missingNumber(int[] arr) {
        //lets go the set way
        Set<Integer> set = new HashSet<>();
        //exculde negative numbers and 0
        for (int ele : arr) {
            if (ele > 0) {
                set.add(ele);
            }
        }
        //lets see what positive number is missing
        int i = 1;
        while (set.contains(i)) {
            i++;
        }
        return i;
    }
}
//we can also use cyclic sort
/*
Dry run 
Consider:
arr = [2, -3, 4, 1, 1, 7]

Initially:
Index:  0   1   2   3   4   5
Array: [2, -3, 4,  1,  1,  7]

Step 1: At index 0, we have 2.

2 belongs at index 1. Swap!
[-3, 2, 4, 1, 1, 7]

Step 2: At index 0, we have -3.

Negative numbers are invalid. Move ahead.

Step 3: At index 1, we have 2.

Already at its correct position. Move ahead.

Step 4: At index 2, we have 4.

4 belongs at index 3. Swap!
[-3, 2, 1, 4, 1, 7]

Step 5: Still at index 2, we have 1.

1 belongs at index 0. Swap!
[1, 2, -3, 4, 1, 7]

Step 6: Still at index 2, we have -3.

Invalid. Move ahead.

Step 7: At index 3, we have 4.

Already correct.

Step 8: At index 4, we have 1.

1 belongs at index 0, but index 0 already contains 1.

We must avoid repeatedly swapping duplicates. Move ahead.

Step 9: At index 5, we have 7.

Invalid because the array length is 6.

Final array:
[1, 2, -3, 4, 1, 7]

Now traverse the array and find the first position where:

arr[i] != i + 1

At index 2:
arr[2] = -3
Expected = 3

Therefore, answer = 3.

class Solution {
    public int missingNumber(int[] arr) {
        int n = arr.length;
        int i = 0;

        // Cyclic sort
        while (i < n) {
            int correct = arr[i] - 1;
            //1.must be greater than 0
            //2.index should be within n
            //3.if its duplicate already filled that space then no prob
            if (arr[i] > 0 && arr[i] <= n &&
                arr[i] != arr[correct]) {

                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            }
            else {
                i++;
            }
        }

        // Find the first missing positive
        for (i = 0; i < n; i++) {
            if (arr[i] != i + 1) {
                return i + 1;
            }
        }
        //what if the number is the next positive number of the last
        return n + 1;
    }
}
*/