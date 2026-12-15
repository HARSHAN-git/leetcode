//https://www.geeksforgeeks.org/problems/knapsack-with-duplicate-items4201/1
/*
lets create a dp where
dp[i] == whats the max val we can get if the capacity is i
for eg: w=[1,2,3] ,v=[10,30,40] , c=5
initialize dp=[0->0,1->0,2->0,3->0,4->0,5->0]

iteration 1)
lets take item of v=10 with w=1
we cant place it in 0, we can only place starting from 1(since w=1)

formula=dp[i]=Math.max(already there val,curr val + dp[how many weight left])
dp[1]=Math.max(dp[i],10+dp[c-w]) //c=1 and w=1
dp[1]=Math.max(dp[1],10+dp[0]) => dp[1]=max(0,10+0) => dp[1]=10 

after placing item with val = 10 and w=1 multiple times 
dp=[0->0,1->10,2->20,3->30,4->40,5->50]

after placing item with val = 30 and w=2 multiple times
dp=[0->0,1->10,2->30,3->40,4->60,5->60]

after placing item with val = 40 and w=3 multiple times
dp=[0->0,1->10,2->30,3->40,4->60,5->70]

so the if capacity c = 5 then the total value will be
dp[5]=60 which is our answer

NOTE: we can start with any weight 
*/
class Solution {
    public int knapSack(int val[], int wt[], int capacity) {
        //create dp arr
        int[] dp=new int[capacity+1]; //cause dp[0]=0 we gotta calculate from capacity 1
        for(int i=0;i<val.length;i++){
            int w=wt[i]; //curr item weight
            int v=val[i]; //curr item val
            for(int j=w;j<=capacity;j++){ //start from the weight which is possible to fit
                dp[j]=Math.max(dp[j],v+dp[j-w]);
            }
        }
        return dp[capacity];
    }
}