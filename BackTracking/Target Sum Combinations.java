//https://www.geeksforgeeks.org/problems/combination-sum-1587115620/1
//best problem to learn combinations dude
//note that the question said we can use the same number any number of times and the order doesnt matter
//we have to avoid duplicate combinations of the same set of answers,so don't move backward in the array indices
import java.util.*;
class Solution {
    public ArrayList<ArrayList<Integer>> targetSumComb(int[] arr, int target) {
        ArrayList<ArrayList<Integer>> res=new ArrayList<ArrayList<Integer>>();
        combinations(res,new ArrayList<Integer>(),arr,target,0); //lets start with the first index
        return res;
    }
    public void combinations(ArrayList<ArrayList<Integer>> res,ArrayList<Integer> curr,int[] arr,int target,int idx){
        if(idx>=arr.length || target<0){
            return;
        }
        if(target==0){
            res.add(new ArrayList<>(curr)); //get a copy,dont point to the list as it changes
            return;
        }
        //1.consider this element
        curr.add(arr[idx]); //adding the curr element to the list
        //stay in the same index
        combinations(res,curr,arr,target-arr[idx],idx);
        // combinations(res,curr,arr,target,idx+1); -> we dont need this cause the below skip does this after picking it once
        
        //2.skip this element (undoing the previous steps too)
        curr.remove(curr.size()-1); //or curr.removeLast() 
        combinations(res,curr,arr,target,idx+1);
        return;
    }
}