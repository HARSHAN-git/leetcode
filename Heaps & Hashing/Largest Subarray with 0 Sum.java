//https://www.geeksforgeeks.org/problems/largest-subarray-with-0-sum/1
//got the idea from -> //https://www.geeksforgeeks.org/dsa/print-all-subarrays-with-0-sum/
//use prefix sum to build an array
//eg:arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7}
//prefsum={6->0,9->1,8->2,5->3,9->4,7->5,9->6,13->7,19->8,7->9,0->10} prefixsum->index
//if you add numbers from ind 2(prefix sum 9 was at ind 1 so) till 4 , then we get sum 0

//we just need to note the index of the element for the first time
//if we encounter the element again then simply diff the curr ind with its first occured ind
//and update the global mx length 
//use hashmap for his duh
import java.util.*;
class Solution {
    int maxLength(int arr[]) {
        //create prefix array
        int n=arr.length;
        int[] pre=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            pre[i]=sum;
        }
        
        //create the hashmap to store element,first occured index
        Map<Integer,Integer> hm=new HashMap<>();
        hm.put(0, -1); //initialize the hashmap *important
        //cause we need consider if the longest subarray sum length of 0 comes 
        //from the begining 
        int mx=0; //max length
        
        //traverse the prefix sum arr to find the largest subarray sum 0
        for(int i=0;i<n;i++){
            int ele=pre[i];
            if(hm.containsKey(ele)){
                int len=i-hm.get(ele);
                mx=Math.max(mx,len);
            }
            else{
                hm.put(ele,i);
            }
        }
        return mx;
    }
}