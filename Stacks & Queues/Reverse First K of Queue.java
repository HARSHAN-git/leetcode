//https://www.geeksforgeeks.org/problems/reverse-first-k-elements-of-queue/1
//just add the firsk k elements to the stack
//pop the elements in the and add it to the res queue to get it in rev order
//add the remaining elements in the q to the res too
import java.util.*;
class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        if(q.size()<k){
            return q;
        }
        //we use a stack to reverse
        Stack<Integer> stk=new Stack<>();
        Queue<Integer> res=new LinkedList<>(); //our result queue
        //lets add the first k elements to the stack
        for(int i=0;i<k;i++){
            stk.push(q.poll());
        }
        //now add the elements from the stk to the res to get it in rev order
        while(!stk.isEmpty()){
            res.offer(stk.pop());
        }
        //now add the remaining elements to the queue
        while(!q.isEmpty()){
            res.offer(q.poll());
        }
        return res;
    }
}