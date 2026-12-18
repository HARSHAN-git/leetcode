//https://www.geeksforgeeks.org/problems/assembly-line-scheduling/1
/*
our dp here can tell us the minimum cost from the particular pos
for two assembly lines dp[pos][0 or 1] 
dp[line][pos] = Minimum time required to reach station pos while being on assembly line line

so we gotta return the min(dp[0][0],dp[0][1]) as our answer

we can go in two ways from a pos , lets consider we are in 0th line
-to the next station in the same assembly line cost+=a[0][pos+1]
-to the next station in the other assembly line cost+=a[1][pos+1]+t[0][pos+1]
*/
import java.util.*;
class Solution {
    public int carAssembly(int[][] a, int[][] t, int[] e, int[] x) {
        //lets consider going from assembly line 0
        int[][] dp=new int[2][a[0].length];
        //lets initialize with -1 so that we know if we visited a state or not
        for(int i=0;i<2;i++){ //yeah dp has only 2 rows
            Arrays.fill(dp[i],-1);
        }
        // //add the starting times 
        // dp[0][0]=e[0]+a[0][0]; //add the first operation time too
        // dp[1][0]=e[1]+a[1][0];

        //start from different lines
        int fromA=recur(a,t,x,dp,0,0) + e[0]; //add the preprocessing cost
        int fromB=recur(a,t,x,dp,0,1) + e[1];
        return Math.min(fromA,fromB);
    }
    public int recur(int[][] a,int[][] t,int[] x,int[][] dp,int pos,int line){
        //Better practice is to check memoization first:
        if(dp[line][pos]!=-1){
            return dp[line][pos];
        }
        if(pos==a[0].length-1){
            return dp[line][pos]=a[line][pos]+x[line];
        }
        //i have two choices
        int pathA=a[line][pos]+recur(a,t,x,dp,pos+1,line); //same path
        //lets change the line
        int alterline=(line==0)?1:0;
        int pathB=t[line][pos+1]+ //wow this one positional increment had me for 30 mins
                  a[line][pos]+recur(a,t,x,dp,pos+1,alterline); //different path
        return dp[line][pos]=Math.min(pathA,pathB);
    }
    
}
