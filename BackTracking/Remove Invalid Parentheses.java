//https://www.geeksforgeeks.org/problems/remove-invalid-parentheses/1
/*
1.we can find the minimal required removals before backtracking 
2.we just have to find the left and right parentheses that do not have its pair 
3.the backtrack fun will remove the opening P if the open 
*/
import java.util.*;
class Solution {
    public List<String> validParenthesis(String s) {
        int[] minimal=findMinimumRemovals(s);
        Set<String> set=new HashSet<>(); //set because we dont want any duplicates
        // (string,result,openP,closeP,index,openP encountered,curr string)
        fun(s,set,minimal[0],minimal[1],0,0,new StringBuilder());
        //they are asking a list to return right so make one
        List<String> res=new ArrayList<>(set);
        Collections.sort(res); //yeah they asked to sort the result
        return res;
    }
    public int[] findMinimumRemovals(String s){
        int openP=0;
        int closeP=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='('){
                openP++;
            }
            else if(c==')'){ //there are alphabets too
                if(openP>0){
                    openP--; //it forms a pair
                }
                else{
                    closeP++; //this one is bochi thesu <like me>
                }
            }
        }
        return new int[]{openP,closeP};
    }
    public void fun(String s,Set<String> set,int openP,int closeP,int ind,int opened,StringBuilder sb){
        //Both removal counts must be zero because we've removed exactly the required number.
        //open == 0 means every opening parenthesis has been matched.
        if(ind==s.length()){
            //after checking if the index is valid only you can move okay
            //we are returning either way so lets check if its an answer
            if(openP==0 && closeP==0 && opened==0){
                set.add(sb.toString());
            }
            return; //this trigger is the index is out of bound or we got a res ,either way
        }
        char c=s.charAt(ind);
        //There are three possible cases
        //Case A: Current character is a normal letter
        if(Character.isLetter(c)){
            sb.append(c); //pick 
            fun(s,set,openP,closeP,ind+1,opened,sb); //move on
            sb.deleteCharAt(sb.length()-1); //undo
        }
        //Case B: Current character is (
        else if(c=='('){
            //Choice 1: Keep it
            sb.append(c); //pick 
            fun(s,set,openP,closeP,ind+1,opened+1,sb); //move on with a new opening
            sb.deleteCharAt(sb.length()-1); //undo
            //Choice 2: Remove it, but only if openP > 0
            //if we have the chance to remove we can skip this parentheses
            if(openP>0){
                //dont update the opening
                fun(s,set,openP-1,closeP,ind+1,opened,sb); //skip without picking
            }
        }
        //Case C: Current character is )
        else{ //must be ')'
            //Choice 1: Keep it, but only if open > 0
            if(opened>0){
                sb.append(c); 
                fun(s,set,openP,closeP,ind+1,opened-1,sb); //its not an opening
                sb.deleteCharAt(sb.length()-1); 
            }
            //Choice 2: Remove it, but only if closeP > 0
            if(closeP>0){
                fun(s,set,openP,closeP-1,ind+1,opened,sb); 
            }
        }
    }
}