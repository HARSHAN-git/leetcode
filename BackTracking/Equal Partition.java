//https://www.geeksforgeeks.org/dsa/tug-of-war/
//easy peasy ,same as earlier partitoin problems
//partition the array in a way that their sums cancel each other
import java.util.*;
public class rough {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        //our target is sum/2
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        int target=sum/2;
        //we are using visited so that we dont calculate the duplicates twice
        boolean[] visited=new boolean[arr.length]; 
        List<Integer> res=new ArrayList<>();
        partition(arr,visited,res,target,0,arr.length/2);
        for(int i:res){
            System.out.print(i+" ");
        }
        System.out.println();
        for(int i=0;i<arr.length;i++){
            if(!visited[i]){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static boolean partition(int[] arr,boolean[] visited,List<Integer> res,int target,int pos,int k){
        if(k==0 && target==0){ //if half of the numbers are calculated either it is the even or odd part,doesnt matter
            return true;
        }
        if(target<0 || k<0|| pos>=arr.length || arr.length-pos<k){ //note:arr.length-pos<k(If fewer elements remain than the number we still need, there's no point exploring that branch.)
            return false;
        }
        for(int i=pos;i<arr.length;i++){
            res.add(arr[i]);   //pick
            visited[i]=true;
            if(partition(arr,visited,res,target-arr[i],i+1, k-1)){
                return true;
            }
            visited[i]=false;
            res.remove(res.size()-1); //undo
        }
        return false;
    }
}
