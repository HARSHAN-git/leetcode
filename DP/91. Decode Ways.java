//https://leetcode.com/problems/decode-ways/
//lets take one digit or two digit if its valid 10<=26
//to avoid TLE use dp
//dp[pos] = Number of ways to decode the string starting from pos
//integrated dp for the TLE solution with eaze
import java.util.*;
class Solution {
    public int numDecodings(String s) {
        int[] dp=new int[s.length()];
        Arrays.fill(dp,-1);
        return recur(s,0,dp);
    }
    public int recur(String s,int pos,int[] dp){
        if(pos == s.length()) return 1;
        if(pos>s.length()) return 0;
        if(s.charAt(pos) == '0') return 0;
        if(dp[pos]!=-1) return dp[pos];
        int take1=recur(s,pos+1,dp); //take 1 digit
        int take2=0;
        //take 2 digit only if its above 10 and below 26
        if(pos+1<s.length()){
            int num=Integer.parseInt(s.substring(pos,pos+2));
            if(num>=10 && num<=26){ //valid
                take2=recur(s,pos+2,dp);
            }
        }
        dp[pos]=take1+take2;
        return dp[pos];
    }
}
//TLE:
/*
class Solution {
    public int numDecodings(String s) {
        return recur(s,0);
    }
    public int recur(String s,int pos){
        if(pos == s.length()) return 1;
        if(pos>s.length()) return 0;
        if(s.charAt(pos) == '0') return 0;
        int take1=recur(s,pos+1); //take 1 digit
        int take2=0;
        //take 2 digit only if its above 10 and below 26
        if(pos+1<s.length()){
            int num=Integer.parseInt(s.substring(pos,pos+2));
            if(num>=10 && num<=26){ //valid
                take2=recur(s,pos+2);
            }
        }
        return take1+take2;
    }
}
*/