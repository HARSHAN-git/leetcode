//https://www.geeksforgeeks.org/dsa/minimum-sum-two-numbers-formed-digits-array-2/
//just dont bother with this question
import java.util.*;
public class rough {
    public static void main(String[] args) {
        int[] arr = {5, 3, 0, 7, 4};
        Arrays.sort(arr);
        StringBuilder num1 = new StringBuilder();
        StringBuilder num2 = new StringBuilder();
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                num1.append(arr[i]);
            }
            else{
                num2.append(arr[i]);
            }
        }
        System.out.print(Integer.parseInt(num1.toString()) + Integer.parseInt(num2.toString()));
    }
}
