//https://www.geeksforgeeks.org/problems/maximum-of-minimum-for-every-window-size3453/1
//monotanic stack
//kinda like product of the arr except itself ,if you know you know
//you know that how in that problem you calculate prefix arr and suffix array
//like that you create left and right monotanic stack
import java.util.*;
class Solution {
    public ArrayList<Integer> maxOfMins(int[] arr) {
        //lets calculate the indices of the previous smaller element and store it in a array
        int n=arr.length;
        int[] left=new int[n];
        Stack<Integer> stk=new Stack<>();
        for(int i=0;i<n;i++){
            while(!stk.isEmpty() && arr[stk.peek()]>=arr[i]){
                stk.pop();
            }
            if(stk.isEmpty()){
                left[i]=-1;
            }
            else{
                left[i]=stk.peek();
            }
            stk.push(i);
        }
        //lets do the same but for the right side
        int[] right=new int[n];
        stk=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!stk.isEmpty() && arr[stk.peek()]>=arr[i]){
                stk.pop();
            }
            if(stk.isEmpty()){
                right[i]=n; //like in calculteWindowlen (boundary condition for r-l-1)
            }
            else{
                right[i]=stk.peek();
            }
            stk.push(i);
        }
        //now lets calculate the windowlen for each element 
        int[] windowlen = new int[n];
        for(int i = 0; i < n; i++){
            windowlen[i] = right[i] - left[i] - 1;
        }
        //now lets calculate the actual answer
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<n;i++){
            //each element knows it window len so place them there
            int len=windowlen[i]; //windowlen of the element
            //convert to 0-based window len (len-1)
            //we need to store max of the curr windowlen
            ans[len-1]=Math.max(ans[len-1],arr[i]);
        }
        //lets fill the windows were they dont have their respective elements(-1)
        //with the min elements in higher window length 
        //from right to left that is (lower windowsize(left)<-higher windowsize(right))
        for(int i=arr.length-2;i>=0;i--){
            // if(ans[i]==-1){
            //     ans[i]=Math.max(ans[i],ans[i+1]);
            // }
            ans[i]=Math.max(ans[i],ans[i+1]);
        }
        //convert ans into a list and return
        ArrayList<Integer> res=new ArrayList<>();
        for(int i:ans){
            res.add(i);
        }
        return res;
    }

}
//i am ashamed by this approach
/*
class Solution {
    public ArrayList<Integer> maxOfMins(int[] arr) {
        int[] windowlen=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            windowlen[i]=calculateWindowlen(arr,i);
        }
        //elements with higher window len can be minimum for 
        //elements wih lower window len
        //for eg: 10 with wl=7 can be minimum for wl=3(10<20) and even wl=4
        
        //lets create a window array that stores the elements for each window size
        int[] ans=new int[arr.length];
        Arrays.fill(ans,-1);
        for(int i=0;i<arr.length;i++){
            int max=-1; //since the constraints said that values>0
            for(int j=0;j<arr.length;j++){
                if(windowlen[j]==i+1){ //cause we need to convert index into window len
                    max=Math.max(max,arr[j]); //consider the element not its windowlen
                }
            }
            ans[i]=max;
        }
        //lets fill the windows were they dont have their respective elements(-1)
        //with the min elements in higher window length 
        //from right to left that is (lower windowsize(left)<-higher windowsize(right))
        for(int i=arr.length-2;i>=0;i--){
            if(ans[i]==-1){
                ans[i]=Math.max(ans[i],ans[i+1]);
            }
        }
        //convert ans into a list and return
        ArrayList<Integer> res=new ArrayList<>();
        for(int i:ans){
            res.add(i);
        }
        return res;
    }
    public int calculateWindowlen(int[] arr,int pos){
        int l=pos-1;
        int r=pos+1; 
        //extend right ,allow equal elements also
        while(r<arr.length && arr[pos]<=arr[r]){
            r++; //it can become arr.length in worst case (for 10)
        }
        //extend left ,Previous smaller or equal
        while(l>=0 && arr[pos]<arr[l]){
            l--; //it can become -1 in worst case (for 10)
        }
        return r-l-1; //length of the window for which the element can be minimum
        //for example 10 can be minimum even if the window len is 7
        //while 20 can be minimum only when window len is 3 [20,30,50]
    }
}
*/