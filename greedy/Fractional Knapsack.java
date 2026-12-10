//https://www.geeksforgeeks.org/problems/fractional-knapsack-1587115620/1
//sort by value per 1kg which is the heart of this problem
import java.util.*;
class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        double ans=0;
        double[][] kp=new double[val.length][2];
        for(int i=0;i<val.length;i++){
            kp[i][0]=val[i];
            kp[i][1]=wt[i];
        }
        //lets order the weights by their value per 1 kg
        Arrays.sort(kp,(a,b)->Double.compare(b[0]/b[1],a[0]/a[1])); //use double here bro
        double weight=0;
        double value=0;
        for(int i=0;i<val.length;i++){
            if(weight+kp[i][1]<=capacity){
                value+=kp[i][0];
                weight+=kp[i][1];
            }
            else{
                double valuePerKg=kp[i][0]/kp[i][1];
                double remainingWeight=capacity-weight;
                value+=remainingWeight*valuePerKg;
                break;
            }
        }
        return value;
    }
}