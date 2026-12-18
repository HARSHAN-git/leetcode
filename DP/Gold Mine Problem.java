//https://www.geeksforgeeks.org/problems/gold-mine-problem2608/1
//lets try dfs and backtracking
//along with dp to avoid TLE
//dp[r][c] = Maximum gold that can be collected 
//starting from cell (r, c) until the last column
import java.util.*;
class Solution {
    int[][] dir={
        {0,1}, //right
        {-1,1},//upper right
        {1,1}, //lower right
    };
    public int maxGold(int[][] mat) {
        //dp to remember the max gold coins in each r,c
        int[][] dp=new int[mat.length][mat[0].length];
        for(int i=0;i<mat.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int mx=0;
        //lets go through each starting point in the first column
        for(int i=0;i<mat.length;i++){
            int curr=dfs(dp,mat,i,0);
            mx=Math.max(mx,curr);
        }
        return mx;
    }
    //the values in the mat are all positive
    public int dfs(int[][] dp,int[][] mat,int r,int c){
        if(r<0 || c<0 || r>=mat.length || c>=mat[0].length){
            return 0;
        }
        if(c==mat[0].length-1){
            return dp[r][c]=mat[r][c];
        }
        if(dp[r][c]!=-1){
            return dp[r][c];
        }
        int right=mat[r][c]+dfs(dp,mat,r,c+1); //right
        int ur=mat[r][c]+dfs(dp,mat,r-1,c+1); //upper right
        int lr=mat[r][c]+dfs(dp,mat,r+1,c+1); //lower right
        return dp[r][c]=Math.max(right,Math.max(ur,lr));
    }
}