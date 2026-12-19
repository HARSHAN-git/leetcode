//https://www.geeksforgeeks.org/problems/minimum-number-of-jumps-1587115620/1
class Solution {
    public int minJumps(int[] arr) {
        if(arr.length==1) return 0;
        if(arr[0]==0){
            return -1;
        }
        //lets try a greedy approach
        int jump=0;
        int currend=0;
        int farthest=0;
        for(int i=0;i<arr.length;i++){
            farthest=Math.max(farthest,i+arr[i]);
            if(i==currend){ //if we jumped the length them increment the length
                jump++;
                currend=farthest;
                //the new currend is the next pit stop
                if(currend>=arr.length-1){
                    return jump;
                }
                //if we cant go any further than here then thats our death
                if(currend == i) {
                    return -1;
                }
            }

        }
        return -1;
    }
}