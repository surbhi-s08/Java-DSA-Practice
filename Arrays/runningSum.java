/*
Problem: Running Sum of 1D Array
LeetCode: 1480

Approach:
1. Create a new array to store running sums.
2. Initialize the first element with nums[0].
3. Add the current element to the previous running sum.
4. Return the resulting array.

Time Complexity: O(n)
Space Complexity: O(n)
*/

/* 
package Arrays;

public class runningSum {

    public static void main(String[] args) {
        Solution s = new Solution();

        int[] nums = {1, 2, 3, 4};
        int[] result = s.runningSum(nums);

        System.out.println(java.util.Arrays.toString(result));
    }
}

class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        int runningSum[] = new int[n];

        runningSum[0] = nums[0];

        for (int i = 1; i < n; i++) {
            runningSum[i] = runningSum[i - 1] + nums[i];
        }

        return runningSum;
    }
}

*/
