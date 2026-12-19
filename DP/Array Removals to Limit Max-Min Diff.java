//https://www.geeksforgeeks.org/problems/array-removals/1
import java.util.*;
class Solution {
    public int removals(int[] arr, int k) {
        Arrays.sort(arr);
        int n=arr.length;
        //lets use sliding window
        //maintain a window where max-min ele is atmost k
        int mx=1;
        int l=0;
        int r=1;
        while(r<n){
            if(l==r){
                r++;
                continue; //if not put then out of bounds
            }
            int diff=arr[r]-arr[l];
            if(diff<=k){
                mx=Math.max(mx,r-l+1);
                r++;
            }
            else{
                l++;
            }
        }
        
        return n-mx;
    }
}