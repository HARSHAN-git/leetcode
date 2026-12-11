//https://www.geeksforgeeks.org/problems/maximum-length-chain-of-pairs/1
import java.util.*;
class Solution {
    public int maxChainLen(int arr[][]) {
        //sort the arr based on the first number and then the second
        //sort based on the finishing index
        Arrays.sort(arr,(a,b)->Integer.compare(a[1],b[1]));
        //lets count the chain length
        int count=0;
        int lastend=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(lastend<arr[i][0]){
                count++;
                lastend=arr[i][1];
            }
        }
        return count;
    }
}
