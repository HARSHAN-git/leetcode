//https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1
//lets use dp to consider the global optimized value instead of greedy
//cause greedy can only be used when the fractions of items can be used
//here also we choose either to pick or not pick like in house robbers
//dp[pos][currwt] -> max value that can be obtained for the curr pos and currwt
import java.util.*;
class Solution {
    public int knapsack(int W, int val[], int wt[]) {
        //we might have differnt pos and currwt for the dp so make it 2D
        int[][] dp=new int[val.length][W+1];
        for(int i=0;i<val.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return recur(W,val,wt,dp,0,0);
    }
    public int recur(int w,int[] val,int[] wt,int[][] dp,int pos,int currwt){
        if(pos>=val.length){
            return 0;
        }     
        if(dp[pos][currwt]!=-1){
            return dp[pos][currwt];
        }
        int pick=0;
        if(currwt + wt[pos] <= w) {
            pick = val[pos] + recur(w, val, wt, dp, pos+1, currwt+wt[pos]);
        }
        int skip=recur(w,val,wt,dp,pos+1,currwt);
        return dp[pos][currwt]=Math.max(pick,skip);
    }
}
/*
//Greedy makes a locally optimal decision but misses the globally optimal combination
//lets try the greedy approach
class Solution {
    public int knapsack(int W, int val[], int wt[]) {
        //let crate the arr that is sorted based on val/weight
        double[][] arr=new double[val.length][2];
        for(int i=0;i<val.length;i++){
            arr[i][0]=val[i];
            arr[i][1]=wt[i];
        }
        //sort based on val/weight
        Arrays.sort(arr,(a,b)->Double.compare(b[0]/b[1],a[0]/a[1]));
        double currwt=0;
        double v=0;
        int pos=0;
        while(pos<val.length){
            if(currwt+arr[pos][1]<=W){
                v+=arr[pos][0];
                currwt+=arr[pos][1];
            }
            pos++;
        }
        return (int)v;
    }
}
*/