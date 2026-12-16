//https://leetcode.com/problems/longest-increasing-subsequence/
//for optimization part we are gonna use tails stack so we have better luck in finding our subsequence length
//eg:ums = [10,9,2,5,3,7,101,18]   tails = [2, 3, 7, 18]
/*
For example:
nums = [4, 10, 4, 3, 8, 9]

The tails array evolves:
Element	tails
4	[4]
10	[4, 10]
4	[4, 10]
3	[3, 10]
8	[3, 8]
9	[3, 8, 9]
*/
class Solution {
    public int lengthOfLIS(int[] nums) {
        //let create a tails arr
        int[] tails=new int[nums.length];
        int size=0;
        for(int i:nums){
            int l=0;
            int r=size;
            while(l<r){
                int mid=l+(r-l)/2;
                if(tails[mid]<i){
                    l=mid+1;
                }
                else{
                    r=mid;
                }
            }
            tails[l]=i;
            if(l==size){
                size++;
            }
        }
        return size;
    }
}
/*
//easy way out-> TC:O(N^2)
//we cant use the same hm strategy as in ->https://practice.geeksforgeeks.org/problems/longest-subsequence-such-that-difference-between-adjacents-is-one4724/1 cause we will lose positional info
//dp[i] = Length of the longest increasing subsequence ending at index i.
class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n+1];
        //initially every individual element is itself an increasing subsequence of length 1
        Arrays.fill(dp,1);
        //lets continue with the largest subsequence in hand
        for(int i=1;i<n;i++){
            for(int j=i-1;j>=0;j--){
                if(nums[i]>nums[j]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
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
*/