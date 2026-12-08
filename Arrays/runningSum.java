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
