//https://www.geeksforgeeks.org/problems/edit-distance3702/1
/*
dp[i][j] = Minimum operations required to convert 
the first i characters of s1 into the first j characters of s2

    DP pattern:
if s1[i-1]=s2[j-1] => dp[i][j]=dp[i-1][j-1]
else,
dp[i][j]=1+min(dp[i][j-1],dp[i-1][j],dp[i-1][j-1])

wanna see a magic trick

            \0   1   2   3   4 <- string index
        0   \g   e   s   e   k <- s2
    0   0   \1   2   3   4   5 <- i or j val
____________\_________________ 
0   g   1   \0   1   2   3   4 <- actual dp starts from here
            \
1   e   2   \0   0   1   2   3
            \
2   e   3   \0   0   0   1   2
            \
3   k   4   \0   0   0   0   1->our ans

the base cases are added for what if s1 or s2 is empty 
*/
class Solution {
    public int editDistance(String s1, String s2) {
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1]; //we do 1 indexing so String s does not go out of bounds
        // Base cases
        for(int i = 0; i <= n; i++){
            dp[i][0] = i;
        }

        for(int j = 0; j <= m; j++){
            dp[0][j] = j;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }
                else{
                    int insert = dp[i][j-1];
                    
                    int delete = dp[i-1][j];
                    
                    int replace = dp[i-1][j-1];
                    
                    dp[i][j] =1 + Math.min(insert,Math.min(delete, replace));
                }
            }
        }
        return dp[n][m];
    }
}