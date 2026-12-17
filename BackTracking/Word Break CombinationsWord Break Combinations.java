//https://www.geeksforgeeks.org/problems/word-break-part-23249/1
/*
This is a hard memo shit ,gambare
s = "aaaaaa"
if the index arrives at 3 ,it again checks for "aaa"
so we need to avoid this using memoization

I will do you a favor and iterate our code, try to understand the logic from this iteration
for this eg:
Input: s = "likegfg", dict[] = ["lik", "like", "egfg", "gfg"]
Output: ["lik egfg", "like gfg"]

1)lik , rest->"egfg" so add "lik egfg" to the res of memo[0](res=["lik egfg"])
2)egfg, rest->base case "" so add "egfg" to the res of memo[3](res=["egfg"]),after loop memo[3]=["egfg"]
3)like(insted of lik),rest->"gfg" so res=["like gfg"],after loop memo[0]=["lik egfg","like gfg"] ->answer
4)gfg, rest->base case "" so res=["gfg"],after loop memo[4]=["gfg"]

final memoization array of lists
memo[0]=["lik egfg","like gfg"] ->this is returned as answer for the function given
memo[1]=[]
memo[2]=[]
memo[3]=["egfg"]
memo[4]=["gfg"]
memo[5]=[]
memo[6]=[]
memo[7]=[""] ->base case(very important) ,thats why memo[s.length()+1]
*/
import java.util.*;
class Solution {
    public ArrayList<String> wordBreak(String[] dict, String s) {
        //lets convert the dict into a hashset to find the substrings quickly
        Set<String> set = new HashSet<>(); //hashset is faster than list,so dont use list
        for(String i:dict){
            set.add(i);
        }
        // memo[i] stores all valid sentences for each index
        ArrayList<String>[] memo = new ArrayList[s.length() + 1];
        return fun(memo,set,s,0); //ArrayList<String>[0] is returned (only one list is returned)
    }
    //our recursive fun for backtracking
    public ArrayList<String> fun(ArrayList<String>[] memo,Set<String> dict,String s,int ind){
        //like in coins sum we need a base 
        if(ind==s.length()){
            ArrayList<String> base=new ArrayList<>();
            base.add(""); //this acts as our base recursion answer
            return base;
        }
        //is this index is already calculated then return that answer
        if(memo[ind]!=null){
            return memo[ind]; //this returns the answer for that index,previously calculated
        }
        //this guy acts as the answer for the curr ind
        ArrayList<String> res = new ArrayList<>();
        for(int i=ind;i<s.length();i++){
            //we need to pick a word from the index left
            //we can increase the word until it is from dict
            String word=s.substring(ind,i+1); //last character is exclusive so i+1
            if(dict.contains(word)){ //wow we found a word
                //keep this word in hold and search for the rest of it
                //eg:["lik egfg", "like gfg"]
                //if we get "lik" then we search for "egfg" before adding
                ArrayList<String> rest=fun(memo,dict,s,i+1);
                //lets add "egfg" to the curr word "lik"
                for(String next:rest){
                    //if there is no words formed after "lik"
                    //just add that word
                    if(next.isEmpty()){
                        res.add(word);
                    }
                    else{
                        //we want "lik egfg"
                        res.add(word+" "+next);
                        //not ["lik"," ","egfg"] by doing this
                        // res.add(word);
                        // res.add(" ");
                        // res.add(next); 
                    }
                }
            }
        }
        //store curr ind answer in memo
        memo[ind]=res;
        return res; //this is what you wanted right
    }
}





