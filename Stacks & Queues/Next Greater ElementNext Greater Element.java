//not next permutation
//https://www.geeksforgeeks.org/problems/next-larger-element-1587115620/1
//this question also speaks in for loop language
//but this language takes too long to speak
import java.util.*;
class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        ArrayList<Integer> ans=new ArrayList<>();
        Stack<Integer> mstk=new Stack<>(); //to maintain the min stk
        Stack<Integer> stk=new Stack<>(); //answer stk
        //since the we want a element greater in the right side
        //lets traverse from right and maintain the largest element in the stack
        //such that the elements in the left can have them
        for(int i=arr.length-1;i>=0;i--){
            while(!mstk.isEmpty() && arr[i]>=mstk.peek()){ //here the = matters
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
//brute force approach 
//this question also speaks in for loop language
//but this language takes too long to speak
// class Solution {
//     public ArrayList<Integer> nextLargerElement(int[] arr) {
//         ArrayList<Integer> ans=new ArrayList<>();
//         for(int i=0;i<arr.length-1;i++){
//             int num=-1;
//             for(int j=i;j<arr.length;j++){
//                 if(arr[j]>arr[i]){
//                     num=arr[j];
//                     break;
//                 }
//             }
//             ans.add(num);
//         }
//         ans.add(-1); //for the last word there is no word to the right
//         return ans;
//     }
// }