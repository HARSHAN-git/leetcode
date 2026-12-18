//https://www.geeksforgeeks.org/problems/ncr1019/1
/* you gotta remeber this dp idea ,its like pascal's triangle they say
Dry Run: n = 5, r = 2
Initially:

dp = [1, 0, 0]
i	dp after iteration
1	[1, 1, 0]
2	[1, 2, 1]
3	[1, 3, 3]
4	[1, 4, 6]
5	[1, 5, 10]
*/
class Solution {
    public int nCr(int n, int r) {
        if(r>n) return 0;
        int[] dp=new int[r+1];
        //we get 0 with nothing
        dp[0]=1;
        for(int i=1;i<=n;i++){
            for(int j=Math.min(i,r);j>=1;j--){
                dp[j]+=dp[j-1];
            }
        }
        return dp[r];
    }
}