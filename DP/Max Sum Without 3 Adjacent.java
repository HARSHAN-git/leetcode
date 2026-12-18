//https://www.geeksforgeeks.org/problems/max-sum-without-adjacents-2/1
//there are two choices:
//pick curr without continuty->[picked,picked,not picked,curr(pick)]
//pick curr with continuty->[picked,not picked,picked,curr(pick)]
class Solution {
    public int findMaxSum(int arr[]) {
        int[] dp=new int[arr.length+3];
        //we are not gonna use the first 3 ones 
        for(int i=0;i<arr.length;i++){
            int pickone=arr[i]+dp[i-2+3];
            int picktwo=0;
            if(i-1>=0){
                picktwo=arr[i]+arr[i-1]+dp[i-3+3];
            }
            dp[i+3]=Math.max(dp[i-1+3],Math.max(pickone,picktwo));
        }
        return dp[arr.length+2];
    }
}