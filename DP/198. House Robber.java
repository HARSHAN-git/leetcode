//https://leetcode.com/problems/house-robber/
//instead of brute force using recursion lets use dp
//dp[i] = Maximum money we can rob starting from index i
/*
eg:nums = [1,2,3,1]
initially: dp=[-1,-1,-1,-1]
for dp[0] ->1+fund(2) & fun(1)
-fun(2) => 3+fun(4) & fun(3)
    -fun(4) out of bounds so return 0
    -fun(3) last element so return that element(1),dp[3]=1
-fun(2) => 3+0 & 1 ,dp[2]=max(3,1)=dp[2]

dp=[-1,-1,3,1]

-fun(1) -> 2+fun(3) & fun(2) =>2+1 & 3
            dp[1]=max(3,3)=3

dp=[-1,3,3,1]

-fun(0) =>1+dp[2] & dp[1] => 1+3 & 3 =>4 & 3
    dp[0]=max(4,3)=>dp[0]=4

return dp[0]=4 which is the answer
*/
import java.util.*;
class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return fun(nums,0,dp);
    }
    public int fun(int[] nums,int pos,int[] dp){
        if(pos>=nums.length){
            return 0;
        }
        //if we have already calculated then return it
        if(dp[pos]!=-1){
            return dp[pos];
        }
        int rob=nums[pos]+fun(nums,pos+2,dp); //rob
        int skip=fun(nums,pos+1,dp); //skip
        dp[pos]=Math.max(rob,skip);
        return dp[pos]; //we need the money from the starting ind
    }
}
//brute force
// class Solution {
//     int mx=0;
//     public int rob(int[] nums) {
//         fun(nums,0,0);
//         return mx;
//     }
//     public void fun(int[] nums,int pos,int curr){
//         if(pos>=nums.length){
//             mx=Math.max(mx,curr);
//             return;
//         }
//         fun(nums,pos+2,curr+nums[pos]); //rob
//         fun(nums,pos+1,curr); //skip
//     }
// }