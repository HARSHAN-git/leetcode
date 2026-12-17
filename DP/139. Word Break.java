//https://leetcode.com/problems/word-break/
//after failing in backtracking lets try memoization
/*
Why Boolean instead of boolean?

Because we need three possible states:
Value	Meaning
null	Not calculated yet
true	Segmentation is possible
false	Segmentation is impossible

1. Iterating through possible prefixes.
2. Recalculating the answer for an already visited index.

Memoization eliminates the second, not the first.
1. Consider this example
s = "aaaaaaa";
wordDict = ["a", "aa", "aaa"];

At index 0, you try:
"a"   → solve(1)
"aa"  → solve(2)
"aaa" → solve(3)

Now consider what happens inside those recursive calls.
solve(0)
  |
  |-- "a" --> solve(1)
  |             |
  |             |-- "a" --> solve(2)
  |             |              |
  |             |              |-- "a" --> solve(3)
  |             |
  |             |-- "aa" --> solve(3)
  |
  |-- "aa" --> solve(2)
  |
  |-- "aaa" --> solve(3)

Therefore:
-Memoization doesn't eliminate these iterations.
-It eliminates repeated calculations of the same starting index.
*/
import java.util.*;
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        //lets cache the answer for each ind
        //cause the answer for the curr ind does not depend of the previous ones
        Boolean[] dp = new Boolean[s.length() + 1]; 
        return solve(s,wordDict,0,dp);
    }
    public boolean solve(String s, List<String> wordDict,int ind,Boolean[] dp){
        if(ind==s.length()){
            return true;
        }
        if(dp[ind]!=null){
            return dp[ind];
        }
        //lets try substring
        for(int i=ind;i<s.length();i++){
            String sub=s.substring(ind,i+1);
            if(wordDict.contains(sub)){
                if(solve(s,wordDict,i+1,dp)){
                   return dp[ind]=true;
                }
            }
        }
        return dp[ind]=false;
    }
}
//recursion and backtracking leads to TLE
/*
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        return solve(s,wordDict,0);
    }
    public boolean solve(String s, List<String> wordDict,int ind){
        if(ind==s.length()){
            return true;
        }
        //lets try substring
        for(int i=ind;i<s.length();i++){
            String sub=s.substring(ind,i+1);
            if(wordDict.contains(sub)){
                if(solve(s,wordDict,i+1)){
                    return true;
                }
            }
        }
        return false;
    }
}
*/