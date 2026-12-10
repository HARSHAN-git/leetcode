//https://www.geeksforgeeks.org/problems/find-maximum-equal-sum-of-three-stacks/1
//dont perform the remove operation in the list cause it is O(n) 
//but the get operation in O(1)
//maintain pointers instead of removing them
import java.util.*;
class Solution {
    public int maxEqualSum(ArrayList<Integer> s1, ArrayList<Integer> s2,
                           ArrayList<Integer> s3) {
        int sum1=sum(s1);
        int sum2=sum(s2);
        int sum3=sum(s3);
        int i=0,j=0,k=0;
        while(s1.size()!=0 && s2.size()!=0 && s3.size()!=0){
            if(sum1==sum2 && sum1==sum3){ //if all are equal we got the answer
                return sum1; //they asked the sum that is equal
            }
            if(sum1>=sum2 && sum1>=sum3){ //trying to remove the ones with greater sum
                sum1-=s1.get(i++); //new sum
            }
            else if(sum2>=sum1 && sum2>=sum3){
                sum2-=s2.get(j++);
            }
            else{
                sum3-=s3.get(k++);
            }
        }
        return 0;
    }
    public int sum(ArrayList<Integer> lst){
        int sum=0;
        for(int i:lst){
            sum+=i;
        }
        return sum;
    }
}