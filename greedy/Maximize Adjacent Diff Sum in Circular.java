//https://www.geeksforgeeks.org/problems/swap-and-maximize5859/1
//shuffle the arr with one small and one great and do the difference sum
import java.util.*;
class Solution {
    public long maxSum(Long[] arr) {
        Arrays.sort(arr);
        Long[] shuffled=new Long[arr.length];
        int count=0;
        int l=0,r=arr.length-1; 
        while(l<=r){
            shuffled[count++]=arr[l++]; //small
            if(l>r){
                break;
            }
            shuffled[count++]=arr[r--]; //big
        }
        long sum=0;
        for(int i=0;i<arr.length;i++){
            int next=(i+1)%arr.length;
            sum+=Math.abs(shuffled[i]-shuffled[next]);
        }
        return sum;
    }
}
