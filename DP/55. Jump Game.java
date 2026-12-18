//dp and recursion TC: O(N^2)
//so we use greedy TC: O(N)
//this is a nice logic
class Solution {
    public boolean canJump(int[] nums) {
        int mxreach=0;
        for(int i=0;i<nums.length;i++){
            if(i>mxreach){ 
                return false;
            }
            mxreach=Math.max(mxreach,i+nums[i]);
        }
        return true;
    }
}
//dp and recursion TC: O(N^2)
/*
class Solution {
    public boolean canJump(int[] nums) {
        //edge case
        if(nums.length==1){
            return true;
        }
        Boolean[] dp=new Boolean[nums.length]; //Boolean because we want the dp to be true,false or null
        return recur(nums,dp,0);
    }
    public boolean recur(int[] nums,Boolean[] dp,int pos){
        //Reaching or crossing the last index means success
        if(pos>=nums.length-1){
            return true;
        }
        if(dp[pos]!=null){
            return dp[pos];
        }
        int jumps=nums[pos];
        if(jumps==0){
            //since coming here leads to false lets store false here in the dp such that
            //if this pos is called again we can say false if we store this pos as false
            return dp[pos]=false;
        }
        for(int i=1;i<=jumps;i++){
            //lets take this jump
            // dp[pos]=recur(nums,dp,pos+i); //no need to store here cause we do that in the above if loop
            // if(dp[pos]){
            //     return true;
            // }
            if(recur(nums,dp,pos+i)){
                return dp[pos]=true;
            }
        }
        return dp[pos]=false; //yeah we didnt get any reachable possibilies in the for loop 
    }
}
*/
/*
dont every try greedy using recursion,its a bad idea
class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        return greedy(nums,0);
    }
    public boolean greedy(int[] nums,int pos){
        if(pos>=nums.length-1){
            return true;
        }
        if(nums[pos]==0){
            return false;
        }
        int nextjump=pos+1;
        for(int i=1;i<=nums[pos];i++){
            //compare the farthest reachable index:
            if((pos+i) + nums[pos+i] > nextjump + nums[nextjump]){
                nextjump = pos+i;
            }
        }
        return greedy(nums,nextjump);
    }
}
*/