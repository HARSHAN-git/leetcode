//https://www.geeksforgeeks.org/problems/pairs-with-specific-difference1533/1
//if you dont remeber this question cuase it has a unique dp formula,then you are cooked
//this easy question uses a fked up dp formula along with a greedy approach
/*
base cases: dp[0]=0 ,dp[1]=0 cause they cant form any pairs
dp[i] = Maximum sum obtainable using the first i elements
i have no words for this dp formula
if the diff is < k then,
dp[i] = Math.max(dp[i], dp[i-2] + arr[i] + arr[i-1]);
else,
dp[i]=dp[i-1]
*/
import java.util.*;
class Solution {
    public int sumDiffPairs(int[] arr, int k) {
        Arrays.sort(arr); //greedy
        int[] dp=new int[arr.length+1];
        //base cases
        dp[0]=0;
        dp[1]=0;
        //if you dont know the formula ,you are cooked
        for(int i=2;i<=arr.length;i++){
            dp[i]=dp[i-1]; //this helps us in maximizing our sum
            //these three lines below needs a national award
            if(arr[i-1]-arr[i-2]<k){
                dp[i] = Math.max(dp[i], dp[i-2] + arr[i-2] + arr[i-1]);
            }
        }
        return dp[arr.length];
    }
}

