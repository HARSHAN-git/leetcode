//https://www.geeksforgeeks.org/problems/maximum-of-all-subarrays-of-size-k3101/1
//we are gonna use monotonic deque with indices in it to work as a sliding window
import java.util.*;
class Pair{
    int val;
    int ind;
    Pair(int val,int ind){
        this.val=val;
        this.ind=ind;
    }
}
class Solution {
    public ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {
        //store the value and the index
        Deque<Pair> dq=new ArrayDeque<>();
        ArrayList<Integer> res=new ArrayList<Integer>();
        for(int i=0;i<arr.length;i++){
        
            // Remove elements outside the current window
            while(!dq.isEmpty() && dq.peekFirst().ind <= i-k){
                dq.pollFirst();
            }
        
            // Maintain decreasing order
            while(!dq.isEmpty() && dq.peekLast().val <= arr[i]){
                dq.pollLast();
            }
        
            dq.offerLast(new Pair(arr[i],i));
        
            // Window is complete
            if(i>=k-1){
                res.add(dq.peekFirst().val);
            }
        }
        return res;
    }
}