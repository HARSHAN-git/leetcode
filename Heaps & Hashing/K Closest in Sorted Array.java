//https://www.geeksforgeeks.org/problems/k-closest-elements3619/1
//you can either use binary search +two pointers or use a diff array and sort it to get our job done
//since they told that the array is sorted lets take advantage of that
//use binary search
import java.util.*;
class Solution {
    public ArrayList<Integer> findKClosest(int[] arr, int k, int x) {
        //optimized apporoach
        //lets find the ind wher x would be inserted
        int pos=bs(arr,x);
        //use two pointers l,r to add which element to the res
        ArrayList<Integer> res=new ArrayList<>();
        int l=pos-1;
        int r=(pos< arr.length && arr[pos]==x)?pos+1:pos; //exclude xth position
        while(k!=0){
            if(l < 0){
                res.add(arr[r++]);
            }
            else if(r >= arr.length){
                res.add(arr[l--]);
            }
            else{
                int left = Math.abs(arr[l] - x);
                int right = Math.abs(arr[r] - x);
            
                if(left < right){
                    res.add(arr[l--]);
                }
                //if its equal then add arr[r] which is the greater element cause the arr is sorted
                else{
                    res.add(arr[r++]);
                }
            }

            k--;
        }
        return res;
    }
    public int bs(int[] arr,int x){
        int l=0;
        int r=arr.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(arr[mid]==x){
                return mid;
            }
            else if(arr[mid]<=x){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return l;
    }
}
//brute force also works
//brute force approach using diff array:
/*
        //lets create a 2d array which stores:
        //[0]->the min diff(Math.abs(arr[i]-x))
        //[1]->actual element value
        int[][] diff=new int[arr.length][2];
        for(int i=0;i<arr.length;i++){
            diff[i][0]=Math.abs(arr[i]-x);
            diff[i][1]=arr[i];
        }
        //sort based on:
        //1.diff
        //2.if diff ties then larger element side
        Arrays.sort(diff,(a,b)->{
            // Sort by increasing difference
            if(a[0] != b[0]){
                return Integer.compare(a[0], b[0]);
            }
            // If differences are equal, prefer larger element
            return Integer.compare(b[1], a[1]);
        });
        //note we dont wanna include elements with diff 0
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(diff[i][0]==0){
                continue;
            }
            if(res.size()==k){
                break;
            }
            res.add(diff[i][1]); //add the element not diff
        }
        return res;
*/