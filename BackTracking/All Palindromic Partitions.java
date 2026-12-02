//https://www.geeksforgeeks.org/problems/find-all-possible-palindromic-partitions-of-a-string/1
/*this is not like the count palindrome which considers odd and even palindromes
you have to simulate it to understand however here is a tip
Input: s = "geeks"
Output: [[g, e, e, k, s], [g, ee, k, s]]

-the iteration starts with the word g and stores rest of the words during recursion and increase in the starting index
-after the first recursion the curr=[g, e, e, k, s] which gets added to our res after base condition res=[[g, e, e, k, s]]
-now the words get removed from curr in backwords until it becomes curr=[g]
-here the e has one more iteration where it becomes 'ee' which is a palindrome
-now the word becomes 'ee' due to the substring instead of 'e' as before and gets added to curr=[g,ee]
-now rest of the recursion flows for the second iteration(i=2) of ind=1(substring(1,2+1)->'ee')
-the fun gets called for the remaining words again and curr=[g, ee, k, s] and after base condition res=[[g, e, e, k, s], [g, ee, k, s]]
-now it gets removed and curr=[g] and 'eek' is not a palindrome
-and curr=[] as 'g' cannot for a palindrome g,ge,gee,geek,geeks ,so thats it

If you get it you get it
*/
import java.util.*;
class Solution {
    public static ArrayList<ArrayList<String>> palinParts(String s) {
        int n=s.length();
        ArrayList<ArrayList<String>> res=new ArrayList<ArrayList<String>>();
        fun(s,n,res,new ArrayList<String>(),0);
        return res;
    }
    public static boolean ispalindrome(int l,int r,String s){
        while(l<=r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public static void fun(String s,int n,ArrayList<ArrayList<String>> res,ArrayList<String> curr,int ind){
        if(ind==n){
            res.add(new ArrayList<String>(curr));
            return;
        }
        for(int i=ind;i<n;i++){
            String word=s.substring(ind,i+1);
            if(ispalindrome(ind,i,s)){
                curr.add(word);
                fun(s,n,res,curr,i+1);
                curr.remove(curr.size()-1);
            }
        }
    }
}
