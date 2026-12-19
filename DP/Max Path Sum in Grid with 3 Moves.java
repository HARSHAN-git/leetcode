//https://www.geeksforgeeks.org/problems/path-in-matrix3805/1
//just like in goldmines problem -> https://www.geeksforgeeks.org/problems/gold-mine-problem2608/1
import java.util.*;
class Solution {
    int[][] dir={
        {1,0},  //down
        {1,-1}, //down left
        {1,1} //down right
    };
    public int maximumPath(int[][] mat) {
        //dp to remember the sum in each r,c
        int[][] dp=new int[mat.length][mat[0].length];
        for(int i=0;i<mat.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int mx=0;
        //lets go through each starting point in the first row
        for(int i=0;i<mat[0].length;i++){
            int curr=dfs(dp,mat,0,i);
            mx=Math.max(mx,curr);
        }
        return mx;
    }
    //the values in the mat are all positive
    public int dfs(int[][] dp,int[][] mat,int r,int c){
        if(r<0 || c<0 || r>=mat.length || c>=mat[0].length){
            return 0;
        }
        if(r==mat.length-1){ //r instead of c 
            return dp[r][c]=mat[r][c];
        }
        if(dp[r][c]!=-1){
            return dp[r][c];
        }
        int down=mat[r][c]+dfs(dp,mat,r+1,c); //down
        int dl=mat[r][c]+dfs(dp,mat,r+1,c-1); //down left
        int dr=mat[r][c]+dfs(dp,mat,r+1,c+1); //down right
        return dp[r][c]=Math.max(down,Math.max(dl,dr));
    }
}