//https://www.geeksforgeeks.org/problems/sum-of-length3345/1
//i hate math stuff
//i hate math stuff, but using hashmap to remember the boundary for sliding window is phenomenal
/*
arr = [1, 2, 1, 3]
Window length:
k = 2

Contribution:
(k*(k+1))/ 2 ->this is genius

Total = 1 + 3 = 4.

Why 3?

Because the valid subarrays ending at index 1 are:
[2]       -> length 1
[1, 2]    -> length 2
*/
import java.util.*;
class Solution {
    public int sumOfLengths(int arr[]) {
        long mod=1_000_000_007; //they asked to return the ans by this mod
        //we use hashing to store the last occurance of an element
        //so that we dont what to move our left pointer of our window
        //until the element is gone 
        //its actually pretty useful 
        HashMap<Integer,Integer> hm=new HashMap<>(); //val,ind
        //lets traverse using a right index instead of a window
        int l=0;
        long ans=0;
        for(int r=0;r<arr.length;r++){
            int ele=arr[r];
            //move l only if the previous occurrence is inside the current window
            if(hm.containsKey(ele) && hm.get(ele) >= l){
                l = hm.get(ele) + 1;
            }
            //update the HashMap regardless of whether the element is new or repeated
            hm.put(ele,r);
            //lets add its contribution
            int k=r-l+1; //window length
            ans+=(long)(k*(k+1)/2)%mod;
        }
        return (int)ans;
    }
}
