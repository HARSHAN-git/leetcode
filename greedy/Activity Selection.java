//https://www.geeksforgeeks.org/problems/activity-selection-1587115620/1
//the only trick here is to sort both arrays with respect to each other
import java.util.*;
class Solution {
    public int activitySelection(int[] start, int[] finish) {
        int n = start.length;
        // 1. Combine into a 2D array [start, finish]
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            intervals[i][0] = start[i];
            intervals[i][1] = finish[i];
        }

        // 2. Sort by finish time (index 1) ascending
        // Change a[1], b[1] to a[0], b[0] if you want to sort by start time instead 
        //but for this problem we need to sort by finish time first
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));

        // 3. Unpack back into original arrays (optional)
        for (int i = 0; i < n; i++) {
            start[i] = intervals[i][0];
            finish[i] = intervals[i][1];
        }
        //lets add the first activity
        int lastact=finish[0];
        int counter=1;
        for(int i=1;i<start.length;i++){
            if(start[i]<=lastact){
                continue;
            }
            else{
                lastact=finish[i];
                counter++;
            }
        }
        return counter;
    }
}
