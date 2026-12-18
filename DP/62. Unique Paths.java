//fill first row and column as 1 and then do
//dp[r][c]=dp[r-1][c]+dp[r][c-1];
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        //lets fill the first row as 1
        for(int i=0;i<n;i++){
            dp[0][i]=1;
        }
        //lets fill the first column as 1
        for(int i=0;i<m;i++){
            dp[i][0]=1;
        }
        //lets create the dp
        for(int r=1;r<m;r++){
            for(int c=1;c<n;c++){
                dp[r][c]=dp[r-1][c]+dp[r][c-1];
            }
        }
        return dp[m-1][n-1];
    }
}