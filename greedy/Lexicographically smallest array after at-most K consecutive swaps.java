
//a simple logic 
//dont check for minimum out of the range k 
class rough{
    public static void main(String[] args){
        int arr[] = {7, 6, 9, 2, 1};
        int n = arr.length;
        int k = 3;
        minimizeWithKSwaps(arr, n, k);
        //Print the final Array
        for (int i=0; i<n; ++i)
            System.out.print(arr[i] +" ");
    }
    public static void minimizeWithKSwaps(int[] arr,int n,int k){
        if(k==0){
            return;
        }
        for(int i=0;i<n-1 && k>0;i++){
            int pos=i;
            for(int j=i+1;j<n;j++){
                //we should swap the first element with the small element within k reach
                //so j should check for elements within the k range to swap it with the curr pos
                if(j-i>k){
                    break;
                }
                if(arr[j]<arr[pos]){
                    pos=j;
                }
            }
            //now swap until you hit the begining or out of swaps
            for(int j=pos;j>i;j--){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                k--;
            }
        }
    }
}
