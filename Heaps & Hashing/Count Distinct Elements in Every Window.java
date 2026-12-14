//https://www.geeksforgeeks.org/problems/count-distinct-elements-in-every-window/1
//easy peasy 
//just use hash map to store the values and its freq
//if a new value thats not in hashmap comes then increment the count 
//if the value with a freq 1 is removed then decrement the count
import java.util.*;
class Solution {
    ArrayList<Integer> countDistinct(int arr[], int k) {
        Map<Integer,Integer> hm=new HashMap<Integer,Integer>();
        ArrayList<Integer> ans=new ArrayList<>();
        //initialize the first window
        int count=0; //unique count
        for(int i=0;i<k;i++){
            int ele=arr[i];
            if(hm.containsKey(ele)){
                hm.put(ele,hm.get(ele)+1);
            }
            else{ //unique
                count++;
                hm.put(ele,1);
            }
        }
        //initialize the ans list
        ans.add(count);
        //move the window
        int l=0;
        int r=k-1;
        while(r<arr.length-1){
            //moving left
            if(hm.get(arr[l])==1){
                hm.remove(arr[l]);
                count--;
            }
            else{
                hm.put(arr[l],hm.get(arr[l])-1); //decrease the freq
            }
            l++;
            //moving right
            r++;
            if(hm.containsKey(arr[r])){
                hm.put(arr[r],hm.get(arr[r])+1);
            }
            else{ //new unique number 
                hm.put(arr[r],1);
                count++;
            }
            ans.add(count);
        }
        return ans;
    }
}