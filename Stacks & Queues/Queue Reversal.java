//https://www.geeksforgeeks.org/problems/queue-reversal/1
//basic idea ig
//store the existing elements in a stack 
//then destack the stack and put the elements back in the queue to reverse it
import java.util.*;
class Solution {
    public void reverseQueue(Queue<Integer> q) {
        Stack<Integer> stk=new Stack<>();
        while(!q.isEmpty()){
            stk.push(q.poll());
        }
        while(!stk.isEmpty()){
            q.offer(stk.pop());
        }
    }
}