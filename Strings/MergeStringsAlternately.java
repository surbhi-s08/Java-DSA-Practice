/* 

package Strings;
/* 
Problem: Merge Strings Alternately
Platform: LeetCode
Question No: 1768

Approach:
1. Find the maximum length of both strings.
2. Traverse both strings using a for loop.
3. Append characters alternately.
4. Check index boundaries before accessing characters.

Time Complexity: O((n + m)^2)
Space Complexity: O(n + m)
*/

/* 

public class MergeStringsAlternately {

    public static void main(String[] args) {
        Solution s = new Solution();

        String result = s.mergeAlternately("abc", "pqr");

        System.out.println(result);
    }
}

class Solution {
    public String mergeAlternately(String word1, String word2) {
        String word3 = "";

        int maxLength = Math.max(word1.length(), word2.length());

        for (int i = 0; i < maxLength; i++) {
            if (i < word1.length()) {
                word3 = word3 + word1.charAt(i);
            }

            if (i < word2.length()) {
                word3 = word3 + word2.charAt(i);
            }
        }

        return word3;
    }
}

*/
