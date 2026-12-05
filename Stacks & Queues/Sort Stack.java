//https://www.geeksforgeeks.org/problems/sort-a-stack/1
//try to learn the recursive way
import java.util.*;
class Solution {
    public void sortStack(Stack<Integer> st) {
        recur(st);
    }
    //to pop recursively 
    public void recur(Stack<Integer> stk){
        if(stk.isEmpty()){
            return;
        }
        int temp=stk.pop();
        recur(stk);
        insert(stk,temp);
    }
    //to place the elements in sorted order recursively
    //you need to truly understand call stack for recursion to do this
    public void insert(Stack<Integer> stk,int temp){
        if(stk.isEmpty() || temp>stk.peek()){
           stk.push(temp); 
           return;
        }
        int greater=stk.pop();
        insert(stk,temp);
        stk.push(greater);
    }
}
//easy way:
// class Solution {
//     public void sortStack(Stack<Integer> st) {
//         int[] arr=new int[st.size()];
//         int ind=0;
//         while(!st.isEmpty()){
//             arr[ind++]=st.pop();
//         }
//         Arrays.sort(arr);
//         for(int i:arr){
//             st.push(i);
//         }
//     }
// }

//recursion but not pure
// class Solution {
//     public void sortStack(Stack<Integer> st) {
//         recur(st);
//     }
//     public void recur(Stack<Integer> stk){
//         if(stk.isEmpty()){
//             return;
//         }
//         int temp=stk.pop();
//         recur(stk);
//         if(stk.isEmpty()){ //this is for the last recursion call
//             stk.push(temp);
//         }
//         else{ //lets compare it with the below element in stack and place it in a decending way
//             Stack<Integer> store=new Stack<>();
//             while(!stk.isEmpty() && stk.peek()>temp){
//                 store.push(stk.pop());
//             }
//             stk.push(temp);
//             while(!store.isEmpty()){
//                 stk.push(store.pop());
//             }
//         }
//     }
// }



