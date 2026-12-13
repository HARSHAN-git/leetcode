//https://www.geeksforgeeks.org/problems/minimum-cost-of-ropes-1587115620/1
//until our pq has only one element (a single rope)
//keep on poping the first two elements and join them and update the cost
//and put them back
import java.util.*;
class Solution {
    public int minCost(int[] arr) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:arr){
            pq.offer(i);
        }
        int cost=0;
        while(pq.size()>1){
            int a=pq.poll();
            int b=pq.poll();
            int c=a+b;
            cost+=c;
            pq.offer(c);
        }
        return cost;
    }
}