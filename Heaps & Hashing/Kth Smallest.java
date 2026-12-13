//https://www.geeksforgeeks.org/problems/kth-smallest-element5635/1
//you can either use min heap or sort the array and return k-1th element
import java.util.*;
class Solution {
    public int kthSmallest(int[] arr, int k) {
        //i am doing this because i am bored
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:arr){
            pq.offer(i);
            while(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }
}
//simplest answer for a medium problem every known to mankind
// Arrays.sort(arr);
// return arr[k-1];

//complexities:
// - Sorting: O(n log n)
// - Max Heap: O(n log k)