//https://www.geeksforgeeks.org/problems/longest-valid-parentheses5657/1
//lets use a stack apporach
/*
The idea:
1. Initially push -1 into the stack. This acts as a boundary.
2. When you encounter (, push its index.
3. When you encounter ):
   - Pop the stack.
   - If the stack becomes empty, push the current index as the new invalid boundary.
   - Otherwise, calculate the valid substring length using:
                length = i - stack.peek()
4. Keep updating the maximum length.
*/
import java.util.*;
class Solution {
    public int maxLength(String s) {
        Stack<Integer> stk=new Stack<>();
        stk.push(-1); //if we get ')' at the begining then we pop -1 and add 0 which is its index
        int mx=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('){
                stk.push(i);
            }
            else{
                int ind=stk.pop();
                if(stk.isEmpty()){ //there is no valid '(' index before this ')'
                    stk.push(i);  //curr invalid index
                }
                else{
                    mx=Math.max(mx,i-stk.peek()); //use the top after removing the valid '(' for the curr pair
                }
            }
        }
        return mx;
    }
}
//failed approach:
// eg:
// s = "()(()"

// My approach:
// - openP = 1
// - closeP = 0
// - minimumRemoval = 1
// - Answer = 5 - 1 = 4
// But the longest valid substring is "()", whose length is 2.
// Why? Because removing characters doesn't necessarily preserve contiguity.

//here is goes my embarasment :( ->
//i am gonna use the findMinimalRemovals from Remove Invalid Parentheses->https://www.geeksforgeeks.org/problems/remove-invalid-parentheses/1
// class Solution {
//     public int maxLength(String s) {
//         int minimumRemoval=findMinimumRemovals(s);
//         return s.length()-minimumRemoval;
//     }
//     public int findMinimumRemovals(String s){
//         int openP=0;
//         int closeP=0;
//         for(int i=0;i<s.length();i++){
//             char c=s.charAt(i);
//             if(c=='('){
//                 openP++;
//             }
//             else if(c==')'){ //there are alphabets too
//                 if(openP>0){
//                     openP--; //it forms a pair
//                 }
//                 else{
//                     closeP++; //this one is bochi thesu <like me>
//                 }
//             }
//         }
//         // return new int[]{openP,closeP}; ->insead of this
//         //return the number of parentheses that should be removed in order to make the string valid
//         return openP+closeP;
//     }
// }