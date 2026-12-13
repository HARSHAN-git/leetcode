//https://www.geeksforgeeks.org/problems/k-th-missing-element-in-natural-numbers/1
//i hate math problems
class Solution {
    public int findKthSmall(int[] arr, int k) {
        //lets use binary search 
        int l=1;
        int r=k+arr.length;
        while(l<=r){
            int mid=l+(r-l)/2;
            //lets count the no of element <= mid in the arr
            int count=0;
            for(int i:arr){
                if(i<=mid){
                    count++;
                }
            }
            int missing=mid-count;
            if(missing<k){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return l;
    }
}