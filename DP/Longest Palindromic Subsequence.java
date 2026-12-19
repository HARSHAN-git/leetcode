//https://www.geeksforgeeks.org/problems/longest-palindromic-subsequence-1612327878/1
//we use a moded LCS dp pattern where we calculate from substring length 2 onwards
//try the simulation its unique
/*
s = "agbdba" , LPS  for this is -> "abdba" output=5 length
dp :
        0   1   2   3   4   5
        a   g   b   d   b   a
0   a   1   1   1   1   3   5

1   g   0   1   1   1   3   3

2   b   0   0   1   1   3   1

3   d   0   0   0   1   1   1

4   0   0   0   0   0   1   1

5   0   0   0   0   0   0   1

unique right
*/
class Solution {
    public int longestPalinSubseq(String s) {
        int n=s.length();
        int[][] dp=new int[n+1][n+1]; //we start from dp[0] and leave dp[n+1]
        for(int i=0;i<n;i++){
            dp[i][i]=1; //single element palindrome yeah
        }
        for(int len=2;len<=n;len++){
            for(int i=0;i+len<=n;i++){
                int j=i+len-1; //-1 because of index ,or just start from len 1 ,your wish
                if(s.charAt(i)==s.charAt(j)){
                    //we +2 because consider the outer 2 elements
                    dp[i][j]=2+dp[i+1][j-1]; //downleft
                }
                else{
                    dp[i][j]=Math.max(dp[i][j-1],dp[i+1][j]); //left,down
                }
            }
        }
        return dp[0][n-1];
    }
}