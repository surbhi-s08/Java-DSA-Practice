/*
Problem: Kids With the Greatest Number of Candies
LeetCode: 1431

Approach:
1. Find the maximum number of candies any kid currently has.
2. Iterate through the array and check if each kid, when given the extra candies, would have the greatest number of candies.
3. Return a list of booleans indicating the result for each kid.

Time Complexity: O(n)
Space Complexity: O(n)
*/


package Arrays;

import java.util.ArrayList;
import java.util.List;

public class kidsWithCandies {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] candies = {2, 3, 5, 1, 3};
        int extraCandies = 3;
        System.out.println(s.kidsWithCandies(candies, extraCandies));
    }
}
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
    int n = candies.length ; 
    List<Boolean> result = new ArrayList<>();
    int maxCandies = 0;
    for (int i = 0 ; i < n ; i++){
         if(candies[i]> maxCandies){
            maxCandies = candies[i];}}
           for (int i = 0 ; i < n ; i++){
              if (candies[i] + extraCandies >= maxCandies) {
                result.add(true);
              } else {
                result.add(false);
             }
    }  
    return result ;
    }
}