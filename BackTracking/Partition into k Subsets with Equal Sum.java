//https://www.geeksforgeeks.org/problems/partition-array-to-k-subsets/1
//same as this problem //https://www.geeksforgeeks.org/problems/subset-sum-problem2014/1
//eg:arr[] = [2, 1, 4, 5, 6], k = 3
class Solution {
    public boolean isPartK(int[] arr, int k) {
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        if(sum%k!=0){
            return false;
        }
        //its true if all k of the combinations of the elements gives us sum/k
        int target=sum/k;
        //since we cannot use the same numbers lets try to remember them if we use it
        boolean[] used=new boolean[arr.length];
        return fun(arr,target,0,used,k,target);
    }
    static boolean fun(int[] arr,int target,int ind,boolean[] used,int k,int ogtarget){
        if(k==0){ //all partition are found
            return true;
        }
        if(target==0){ //we found one partition of sum = target
            return fun(arr,ogtarget,0,used,k-1,ogtarget);
        }
        if(ind>=arr.length || target<0){ //if the current choise leads to negative number then its a wrong path
            return false;
        }
        for(int i=ind;i<arr.length;i++){
            //pick this number and if the choise is correct then return true
            //but who will tell if the choise made is correct,the future recursive calls
            if(used[i]){ //if this number already used then move to the next number
                continue;
            }
            used[i]=true;
            if(fun(arr,target-arr[i],i+1,used,k,ogtarget)){
                return true;
            }
            used[i]=false;
            //if the code comes here means that the number choosen has failed to add up the sum for the particular partition or none at all
            //we can use this number for other partitions (if it can)
            //so lets skip this number and move to the next element
        }
        return false;
    }
}