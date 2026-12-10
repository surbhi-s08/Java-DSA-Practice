/*
Problem: Final Value of Variable After Performing Operations
LeetCode: 2011

Approach:
1. Initialize a variable X to 0.
2. Iterate through the input array and update X based on the operation.
3. Return the final value of X.

Time Complexity: O(n)
Space Complexity: O(1)
*/

/* 
package Arrays;

public class finalValueAfterOperations {

    public static void main(String[] args) {
        Solution s = new Solution();
        String[] operations = {"--X", "X++", "X++"};
        System.out.println(s.finalValueAfterOperations(operations));
    }
}


class Solution {
    public int finalValueAfterOperations(String[] operations) {
      int X = 0;
      int n = operations.length ;
      for(int i = 0 ; i < n ; i++){
        String W = operations[i];
        if(W.equals("X++") || W.equals("++X")){
            X = X + 1 ;
        }
         if(W.equals("X--") || W.equals("--X")){
            X = X - 1;
        }
      }
      return X;  
    }
}

    */