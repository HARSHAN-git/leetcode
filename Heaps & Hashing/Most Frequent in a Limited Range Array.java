//https://www.geeksforgeeks.org/problems/maximum-repeating-number4858/1
//i am bored of heaps and used a freq array instead
class Solution {
    public int maxRepeating(int k, int[] arr) {
        //lets initialize an array of k to store the freq
        int[] freq=new int[k];
        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        int mxfreq=-1;
        int minele=Integer.MAX_VALUE;
        for(int i=0;i<k;i++){
            if(freq[i]>mxfreq){
                mxfreq=freq[i];
                minele=i;
            }
            //if same freq then choose the smallest one
            else if(freq[i]==mxfreq){
                minele=Math.min(minele,i);
            }
        }
        return minele;
    }
}