//https://www.geeksforgeeks.org/problems/stack-permutations/1
//easiest meadium i have encountered so far
//just simulate what the question said using a stk and a queue 
//return if the stk is empty after all elements in a is processed
import java.util.*;
class Solution {
    public boolean validateOp(int[] a, int[] b) {
        //lets use queue for b to compare the elements with the stack
        Queue<Integer> bq=new LinkedList<>();
        for(int i:b){
            bq.offer(i);
        }
        Stack<Integer> stk=new Stack<>();
        for(int i:a){
            stk.push(i);
            while(!stk.isEmpty()
            && !bq.isEmpty()
            && stk.peek()==bq.peek()){
                stk.pop();
                bq.poll();
            }
        }
        return stk.isEmpty();
    }
}