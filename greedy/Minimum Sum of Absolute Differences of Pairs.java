//https://www.geeksforgeeks.org/problems/minimum-sum-of-absolute-differences-of-pairs/1
//dont even bother to look at it
import java.util.*;
class Solution {
    public int findMinSum(int[] a, int[] b) {
        Arrays.sort(a);
        Arrays.sort(b);
        int sum=0;
        for(int i=0;i<a.length;i++){
            int diff=Math.abs(a[i]-b[i]);
            sum+=diff;
        }
        return sum;
    }
};