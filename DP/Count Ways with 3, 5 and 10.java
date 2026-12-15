//https://www.geeksforgeeks.org/problems/reach-a-given-score-1587115621/1
//dp[i] => no of combinations for the given score
//i am proud of myself for doing this question on my own
//the genius part was the base case dp[0]=1
//if 8 means we do 8-5=3 ,then we add dp[3] to dp[8]
class Solution {
    public int countWays(int n) {
        int[] score={3,5,10};
        int[] dp=new int[n+1];
        //we can get 0 score with not giving any coins so 1
        //base case
        dp[0]=1;
        for(int s:score){
            for(int comb=s;comb<=n;comb++){
                dp[comb]+=dp[comb-s];
            }
        }
        return dp[n];
    }
}