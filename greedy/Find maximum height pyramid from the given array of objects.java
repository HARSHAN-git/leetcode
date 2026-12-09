//https://www.geeksforgeeks.org/dsa/find-maximum-height-pyramid-from-the-given-array-of-objects/
//childs play
//just satisfy the two conditions
import java.util.*;
class rough{
    public static  void main (String[] args){
            int []boxes = {40, 100, 20, 30};
            int n = boxes.length;
            System.out.println(maxLevel(boxes));
    }
    public static int maxLevel(int[] boxes){
        int level=1;
        Arrays.sort(boxes);
        //lets place the smallest box at the top
        int prev_width=boxes[0];
        int prev_length=1;
        //there are two conditions the next level of the pyramid must have 
        //greater width and count of boxes than the one above
        int curr_width=0;
        int curr_length=0;
        for(int i=1;i<boxes.length;i++){
            curr_width+=boxes[i];
            curr_length++;
            if(curr_length>prev_length && curr_width>prev_width){
                prev_length=curr_length;
                prev_width=curr_width;
                curr_length=0;
                curr_width=0;
                level++;
            }
        }
        return level;
    }
}