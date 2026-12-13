//https://www.geeksforgeeks.org/problems/kth-largest-element-in-a-stream2220/1
//again heap using priority queue
import java.util.*;
class Solution {
    static ArrayList<Integer> kthLargest(int[] arr, int k) {
        ArrayList<Integer> res=new ArrayList<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:arr){
            pq.offer(i);
            if(pq.size()<k){
                res.add(-1);
            }
            else{
                while(pq.size()>k){
                    pq.poll();
                }
                res.add(pq.peek());
            }
        }
        return res;
    }
}