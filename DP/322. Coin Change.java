//https://leetcode.com/problems/coin-change/
//dp[i] represents the fewer coin combinations to make i
//you wont forget this question
import java.util.*;
class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp=new int[amount+1];
        //lets set to a high value such that we find the miniumum
        Arrays.fill(dp,amount+1);
        dp[0]=0; //yeah we can get 0 amount by using no coins ,its possible
        for(int i=1;i<=amount;i++){
            for(int coin:coins){
                if(coin<=i){
                    dp[i]=Math.min(dp[i],1+dp[i-coin]);
                }
            }
        }
        return dp[amount]==amount+1?-1:dp[amount];
    }
}