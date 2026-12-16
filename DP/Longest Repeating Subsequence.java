//https://www.geeksforgeeks.org/problems/longest-repeating-subsequence2004/1
//i tried creating a dp table where
// - Match + different indices → 1 + dp[i-1][j-1]
// - Otherwise → max(dp[i-1][j], dp[i][j-1])
//eg: s="axxzxy"
/*

    a   x   x   z   x   y
a   0   0   0   0   0   0

x   0   0   1   0   1   0

x   0   1   1   1   1   1

z   0   1   1   1   1   1

x   0   1   2   2   2   2

y   0   1   2   2   2   2

*/
class Solution {
    public int longestRepeatingSubseq(String s) {
        int n=s.length();
        int[][] dp=new int[n+1][n+1]; //we do 1 indexing so String s does not go out of bounds
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i!=j && s.charAt(i-1)==s.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][n];
    }
}
/*
BONUS DP PATTERNS:
Let's understand the variations
A. Longest Repeating Subsequence

Exactly what you implemented:
if (i != j && a.charAt(i-1) == a.charAt(j-1))

B. Minimum Deletions to Make Two Strings Equal

Find the LCS first.

Then:
deletions = (n - lcs) + (m - lcs);

Why? We retain the common subsequence and delete everything else.

C. Minimum Insertions to Make a String Palindrome

Reverse the string and calculate LCS.
String rev = new StringBuilder(s).reverse().toString();

Then:
minimumInsertions = n - lcs;

The LCS gives us the longest palindromic subsequence.
*/