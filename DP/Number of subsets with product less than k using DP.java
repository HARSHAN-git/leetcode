/*
dp[p] = Number of subsets whose product is exactly p
For every element, we have two choices:
- Include the element in our subset
- Don't include the element in our subset
We process elements individually so that we never accidentally use an element multiple times
eg:
arr = {2, 4}
k = 12;

First, we process 2, then 4.
After processing 2, our DP knows all possible products using {2}
After processing 4, our DP knows all possible products using {2, 4}

if we go forward then the elements will be used multiple times so we go from backwards and yeah you should remember this for this product sum
*/
public class rough {
    public static void main(String[] args) {
        int arr[] = {2, 4, 5, 3};
        int k = 12;
        System.out.println(fun(arr,k));;
    }
    public static int fun(int[] arr,int k){
        int[] dp=new int[k+1];
        dp[1]=1; ///cause its the multiplicative identity
        for (int ele : arr) {
            for (int p = k; p >= ele; p--) {
                if (p%ele == 0) {
                    dp[p]+= dp[p/ele];
                }
            }
        }
        int ans = 0;

        for (int p = 1; p <= k; p++) {
            ans += dp[p];
        }

        return ans - 1; // Exclude empty subset
    }
}
