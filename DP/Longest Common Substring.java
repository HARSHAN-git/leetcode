//https://www.geeksforgeeks.org/problems/longest-common-substring1452/1
//classic Longest Common substring problem do dp[i][j]=1+d[i-1][j-1] if the characters match
//dp pattern:
//same->1+dp[i-1][j-1]
class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1]; //+1 to avoid out of bounds for i-1,j-1
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }
            }
        }
        int mx=0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                mx=Math.max(mx,dp[i][j]);
            }
        }
        return mx;
    }
}