//https://leetcode.com/problems/top-k-frequent-elements/
//lets use max heap to only contian the k most frequent elements
import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //lets sort the arr
        Arrays.sort(nums);
        int[] res=new int[k]; //arr to store the ans
        //lets maintian a max heap of capacity k,that stores [freq,elements]
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        int ele=nums[0];
        int count=1;
        for(int i=1;i<nums.length;i++){
            int curr=nums[i];
            if(curr==ele){
                count++;
                continue;
            }
            //place our last element in the pq
            pq.offer(new int[]{ele,count});
            //dont forget to maintain the capacity of k elements
            while(pq.size()>k){
                pq.poll();
            }
            //our new element
            ele=curr;
            count=1;
        } 
        // Process the last element
        pq.offer(new int[]{ele,count});
        //capacity check after inserting the last element
        while(pq.size()>k){
            pq.poll();
        }
        //return the resultant arr
        for(int i=0;i<k;i++){
            int[] curr=pq.poll();
            res[i]=curr[0];
        }
        return res;
    }
}