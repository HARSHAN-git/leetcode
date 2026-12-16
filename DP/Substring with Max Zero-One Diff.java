//https://www.geeksforgeeks.org/problems/maximum-difference-of-zeros-and-ones-in-binary-string4111/1
//i am going to initialize the first 0 with 1
class Solution {
    int maxSubstring(String s) {
        //lets try kadane's algorithm
        int mx=0;
        int count=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='0'){
                count++;
            }
            else{
                count--;
            }   
            count=Math.max(0,count);
            mx=Math.max(mx,count);
        }
        return mx==0?-1:mx;
    }
}
/*
tried dp
//if i encounter a 0 then i will do dp[i]=dp[i-1]+1
//if i encounter a 1 then i will do dp[i]=dp[i-1]-1
        int[] dp=new int[s.length()];
        int mx=0;
        if(s.charAt(0)=='0'){
            dp[0]=1;
            mx=1;
        }
        else{ //if '1'
            dp[0]=0;
        }
        for(int i=1;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='0'){
                dp[i]=dp[i-1]+1;
            }
            else{ //if '1'
                dp[i]=dp[i-1]-1;
            }
            mx=Math.max(mx,dp[i]);
        }
        return mx;
*/