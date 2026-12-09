/*
Problem: Maximum Wealth
LeetCode: 1672

Approach:
1. Initialize a variable to store the maximum wealth.
2. Iterate through each customer.
3. For each customer, calculate their total wealth.
4. Update the maximum wealth if the current customer's wealth is greater.
5. Return the maximum wealth.

Time Complexity: O(m * n)
Space Complexity: O(1)
*/

/* 
package Arrays;

public class maximumWealth {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] accounts = {{1, 2, 3}, {3, 2, 1}};
        System.out.println(s.maximumWealth(accounts));
    }
}

class Solution {
    public int maximumWealth(int[][] accounts) {
      int m = accounts.length ;
      int maxWealth = 0;
      for (int i = 0 ; i<m ; i++)  {
        int currentWealth = 0 ;
         int n = accounts[i].length ;
         for(int j = 0 ; j<n ; j++){
            currentWealth += accounts[i][j];
        }
        if(currentWealth>maxWealth)
        maxWealth = currentWealth ;
      }
      return maxWealth ;
    }
}

*/