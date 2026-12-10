//https://www.geeksforgeeks.org/dsa/minimum-cost-for-acquiring-all-coins-with-k-extra-coins-allowed-with-every-coin/
//not worth you time
//just do as the question says
import java.util.*;
public class rough {
    public static void main(String[] args) {
        int[] coins= {1, 2, 5, 10, 20, 50};
        int k=3;
        System.out.println(fun(coins,k));
    }
    public static int fun(int[] coins,int k){
        Arrays.sort(coins);
        int sum=0;
        int coinsleft=coins.length;
        for(int i:coins){
            if(coinsleft<=0){
                break;
            }
            sum+=i;
            coinsleft-=k;
        }
        return sum;
    }
}
