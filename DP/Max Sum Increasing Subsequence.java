//https://www.geeksforgeeks.org/problems/maximum-sum-increasing-subsequence4749/1
//gonna use the approach from 300. Longest Increasing Subsequence
//ref->//https://leetcode.com/problems/longest-increasing-subsequence/
class Solution {
    public int maxSumIS(int arr[]) {
        int n=arr.length;
        int[] dp=new int[n+1];
        for(int i=0;i<arr.length;i++){
            dp[i+1]=arr[i];
        }
        for(int i=1;i<=n;i++){
            for(int j=i-1;j>=1;j--){
                if(arr[i-1]>arr[j-1]){
                    dp[i]=Math.max(dp[i],arr[i-1]+dp[j]);
                }
            }
        }
        //lets get the overall max subsequence
        int mx=0;
        for(int i:dp){
            if(i>mx){
                mx=i;
            }
        }
        return mx;
    }
}