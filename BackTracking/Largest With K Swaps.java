//https://www.geeksforgeeks.org/problems/largest-number-in-k-swaps-1587115620/1
//i am thinking kinda like in traped in the rain water problem using two pointers
//greed doesnt work for this 
//eg:k =3, s =42431636
//my output:66441233
//correct  :66441332
//so backtracking it is
// our strategy should be:
// 1. Maximize index 0.
// 2. Once index 0 is maximized, maximize index 1
// 3. Then maximize index 2
// 4. Continue until we run out of swaps
class Solution {
    long max;
    public String findMaximumNum(String s, int k) {
        int n=s.length();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(Character.toString(s.charAt(i)));
        }
        max=Long.parseLong(s);
        recur(arr,k,0);
        return Long.toString(max);
    }
    public void recur(int[] arr,int k,int pos){
        if(k==0 || pos == arr.length - 1){
            long curr=0;
            for(int i:arr){
               curr=curr*10+i; 
            }
            max=Math.max(max,curr);
            return;
        }
        //find the maximum after pos
        int currmax=arr[pos];
        for(int i=pos+1;i<arr.length;i++){
            if(arr[i]>currmax){
                currmax=arr[i];
            }
        }
        //no need to change if our curr pos is the maximum
        if(arr[pos]==currmax){
            recur(arr,k,pos+1);
            return;
        }
        else{
            //go through multiple occurances of maximum
            for(int i=pos+1;i<arr.length;i++){
                if(arr[i]==currmax){
                    //swap
                    int temp=arr[i];
                    arr[i]=arr[pos];
                    arr[pos]=temp;
                    recur(arr,k-1,pos+1);//go to next index
                    //undo
                    int temp2=arr[i];
                    arr[i]=arr[pos];
                    arr[pos]=temp2;
                }
            }
        }
    }
}
//if long does not work then try to maintain the maximum as a string
/*
class Solution {
    String max;

    public String findMaximumNum(String s, int k) {
        max = s;

        int[] arr = new int[s.length()];

        for (int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i) - '0';
        }

        recur(arr, k, 0);
        return max;
    }

    public void recur(int[] arr, int k, int pos) {

        // Update maximum
        StringBuilder sb = new StringBuilder();

        for (int i : arr) {
            sb.append(i);
        }

        String curr = sb.toString();

        if (curr.compareTo(max) > 0) {
            max = curr;
        }

        if (k == 0 || pos == arr.length - 1) {
            return;
        }

        int currmax = arr[pos];

        for (int i = pos + 1; i < arr.length; i++) {
            currmax = Math.max(currmax, arr[i]);
        }

        if (arr[pos] == currmax) {
            recur(arr, k, pos + 1);
            return;
        }

        for (int i = pos + 1; i < arr.length; i++) {

            if (arr[i] == currmax) {

                int temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;

                recur(arr, k - 1, pos + 1);

                // Backtracking
                temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;
            }
        }
    }
}
*/

//failed greedy approach 
// for(int l=0;l<n-1;l++){
//     if(k==0){
//       break;
//   }
//   int maxpos=l+1;
//   for(int r=l+1;r<n;r++){
//       if(arr[r]==arr[maxpos]){
//           maxpos=r;
//       }
//       if(arr[r]>arr[maxpos]){
//         maxpos=r;
//       }
//   } 
//     if(arr[l]<arr[maxpos]){
//         int temp=arr[maxpos];
//       arr[maxpos]=arr[l];
//       arr[l]=temp;
//       k--;
//     }
//     if(k==0){
//         break;
//     }
// }