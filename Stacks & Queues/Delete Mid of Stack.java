//https://www.geeksforgeeks.org/problems/delete-middle-element-of-a-stack/1
/*
since our recursion starts from the top it deletes the mid from the top 
if you simply assing mid=(s.size()+1)/2
so we do mid=s.size()-(s.size()+1)/2+1 to get the middle from bottom
for eg: top ->40->30->20->10->  bottom 
we gotta delete 20 not 30
overall size=before middle+after middle
after middle=[(s.size()+1)/2+1]-size (we need positive so put size in the front)
*/
import java.util.*;
class Solution {
    public void deleteMid(Stack<Integer> s) {
        int mid=s.size()-(s.size()+1)/2+1;
        recur(s,mid,1);
    }
    public void recur(Stack<Integer> s,int mid,int processed){
        if(processed==mid){
            s.pop();
            return;
        }
        int temp=s.pop();
        recur(s,mid,processed+1);
        s.push(temp);
    }
}