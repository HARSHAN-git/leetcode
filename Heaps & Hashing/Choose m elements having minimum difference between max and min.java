//https://www.geeksforgeeks.org/dsa/k-numbers-difference-maximum-minimum-k-number-minimized/
//just normal sliding window
import java.util.*;
public class rough {
    public static void main(String[] args) {
        int arr[] = {7, 3, 2, 4, 9, 12, 56}; //{2,3,4,7,9,12,56}
        int m=3;
        System.out.println(findMinDiff(arr,m));
    }
    public static int findMinDiff(int arr[],int m){
        Arrays.sort(arr);
        //use sliding window to move the window of size m
        //select then update the cost by diffing last and first element of the window
        int cost=Integer.MAX_VALUE;
        //set initial window boundary
        int l=0; 
        int r=m-1;
        while(r<arr.length){
            int diff=arr[r]-arr[l];
            cost=Math.min(cost,diff);
            l++;
            r++;
        }
        return cost;
    }
}
