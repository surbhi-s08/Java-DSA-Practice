/*
Problem: Get Concatenation
LeetCode: 1929

Approach:
1. Initialize an array of size 2 * n.
2. Iterate through the input array and fill the result array with the same elements twice.
3. Return the result array.

Time Complexity: O(n)
Space Complexity: O(n)
*/
 /* 
package Arrays;

public class getConcatenation {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {1, 2, 1};
        System.out.println(java.util.Arrays.toString(s.getConcatenation(nums)));
    }
}

class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }
        return ans;
    }
}

*/