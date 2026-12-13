//https://www.geeksforgeeks.org/problems/k-largest-elements4206/1
//again use max heap of capacity k
import java.util.*;
class Solution {
    public ArrayList<Integer> kLargest(int[] arr, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:arr){
            pq.offer(i);
            while(pq.size()>k){
                pq.poll();
            }
        }
        ArrayList<Integer> res=new ArrayList<>();
        while(!pq.isEmpty()){
            res.add(pq.poll());
        }
        Collections.sort(res,Collections.reverseOrder());
        return res;
    }
}
