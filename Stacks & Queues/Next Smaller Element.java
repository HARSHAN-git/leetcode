//https://www.geeksforgeeks.org/problems/immediate-smaller-element1142/1
//just like next larger element below
//opposite of ->https://practice.geeksforgeeks.org/problems/next-larger-element-1587115620/1https://practice.geeksforgeeks.org/problems/next-larger-element-1587115620/1
import java.util.*;
class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        ArrayList<Integer> ans=new ArrayList<>();
        Stack<Integer> mstk=new Stack<>(); //to maintain the min stk
        Stack<Integer> stk=new Stack<>(); //answer stk
        //since the we want a element smaller in the right side
        //lets traverse from right and maintain the smallest element in the min stack
        //such that the elements in the left can have them
        for(int i=arr.length-1;i>=0;i--){
            while(!mstk.isEmpty() && arr[i]<=mstk.peek()){ //here the = matters
                mstk.pop();
            }
            if(mstk.isEmpty()){
                mstk.push(arr[i]);
                stk.push(-1);
            }
            else{
                stk.push(mstk.peek());
                mstk.push(arr[i]);
            }
        }
        while(!stk.isEmpty()){
            ans.add(stk.pop());
        }
        return ans;
    }
}