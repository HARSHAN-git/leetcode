//https://leetcode.com/problems/climbing-stairs/
//gonna use 1dp 
//dp[i] represents how many ways are there to climb upto ith stair
//define base cases *important
//Remember: Whenever a DP problem asks for the number of ways, think about how many distinct paths can lead to the current state.
class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        //base cases
        dp[0] = 1;
        dp[1] = 1;
        for(int i=2;i<=n;i++){ //traverse the dp and fill the ways for each star size
            //no need to maximize here
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}
/*
dont over complecate things->
for(int steps=1;steps<=n;steps++){ //lets start from single steps to n steps
//(i) starts from steps cause we cant take more steps than the no of stairs itself
    for(int i=steps;i<=n;i++){ //traverse the dp and fill the ways for each star size
        //no need to maximize here
        dp[i]=dp[i-1]+dp[i+2];
    }
}
*/