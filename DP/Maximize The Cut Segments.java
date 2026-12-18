//https://www.geeksforgeeks.org/problems/cutted-segments1642/1
//lets do it like coin change sum
//dp[i] => max segments that can be formed for rod length i
import java.util.*;
class Solution {
    public int maximizeCuts(int n, int x, int y, int z) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        dp[0]=0;
        int[] cuts={x,y,z};
        for(int i=1;i<=n;i++){
            for(int cut:cuts){
                if(cut<=i && dp[i-cut]!=-1){ //we dont want to divide
                //it into not possible lengths
                    dp[i]=Math.max(dp[i],1+dp[i-cut]); 
                }
            }
            
        }
        //if not possible then return 0 as the segment cannot be divided
        return Math.max(0,dp[n]);
    }
}
