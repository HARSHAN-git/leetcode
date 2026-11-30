//https://www.geeksforgeeks.org/problems/subset-sum-problem2014/1
/*
the thing i know is if there are two possibilities of these two subsets
1.both having an even sum -> the overall set sum is even => even+even
2.both having a odd sum-> the overall set sum in even => odd + odd
conclusion-> so if a set sum is odd then it cannot be divided into two
        equal subsets with same sums 
        
this problem is simple but very important to understand how recursion works
*/
class Solution {
    static boolean equalPartition(int arr[]) {
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        if(sum%2==1){
            return false;
        }
        //its true if any of the combinations of the elements gives us sum/2
        int target=sum/2;
        return fun(arr,target,0);
    }
    static boolean fun(int[] arr,int target,int ind){
        if(target==0){
            return true;
        }
        if(ind>=arr.length || target<0){ //if the current choise leads to negative number then its a wrong path
            return false;
        }
        for(int i=ind;i<arr.length;i++){
            //pick this number and if the choise is correct then return true
            //but who will tell if the choise made is correct,the future recursive calls
            if(fun(arr,target-arr[i],i+1)){
                return true;
            }
            //if the code comes here means that the number choosen has failed to add up the sum
            //so lets skip this number and move to the next element
        }
        return false;
    }
}