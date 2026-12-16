//https://www.geeksforgeeks.org/problems/longest-sub-sequence-such-that-difference-between-adjacents-is-one2558/1
//map.get(x) = Length of the longest valid subsequence ending with value x, considering elements processed so far
import java.util.*;
class Solution {
    public int longestSubseq(int[] arr) {
        int n=arr.length;
        //we will store the element and its longest subsequence length
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i:arr){
            int curr=1;
            if(hm.containsKey(i-1)){
                curr=Math.max(curr,hm.get(i-1)+1);
            }
            if(hm.containsKey(i+1)){
                curr=Math.max(curr,hm.get(i+1)+1);
            }
            hm.put(i,curr);
        }
        int mx=0;
        for(int val:hm.values()){
            if(val>mx){
                mx=val;
            }
        }
        return mx;
    }
}
//TLE
/*
class Solution {
    public int longestSubseq(int[] arr) {
        int n=arr.length;
        int[] dp=new int[n];
        //every element can form a subsequence of 1
        Arrays.fill(dp,1);
        //lets continue with the largest subsequence in hand
        for(int i=1;i<n;i++){
            int diffpos=-1;
            for(int j=i-1;j>=0;j--){
                if(Math.abs(arr[i]-arr[j])==1){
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
