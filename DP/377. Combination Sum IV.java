//https://leetcode.com/problems/combination-sum-iv/
//like in coins ,lets try for smaller target first and eventually reach the actual target
//dp[i]->no of combinations for target i
class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp=new int[target+1];
        //since we need maximum combinations opposite of coin change problem
        //lets keep the dp initialized as 0s
        //we can construct target 0 with nothing so
        dp[0]=1;
        for(int i=1;i<=target;i++){
            for(int num:nums){
                if(num<=i){
                    dp[i]+=dp[i-num];
                }
            }
        }
        return dp[target];
    }
}