//https://www.geeksforgeeks.org/problems/get-minimum-element-from-stack/1
//just use two arrs,one for normal stk and one for min stk
//sort the minstk arr each time when you push an element and thats it
import java.util.*;
class SpecialStack {
    int[] stk;
    int[] mstk;
    int s;
    int m;
    public SpecialStack() {
        // Define Stack
        //they have given 10^5 operations ,in worst case they all may be push
        stk=new int[100005];
        mstk=new int[100005];
        s=-1;
        m=-1;
        Arrays.fill(stk,-1);
        Arrays.fill(mstk,Integer.MAX_VALUE);
    }

    public void push(int x) {
        // Add an element to the top of Stack
        stk[++s]=x;
        mstk[++m]=x;
        Arrays.sort(mstk);
    }

    public void pop() {
        // Remove the top element from the Stack
        int num=stk[s];
        stk[s--]=-1;
        //we can binary search the element in the mstk
        int l=0;
        int r=100004;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(mstk[mid]==num){
                mstk[mid]=Integer.MAX_VALUE;
                break;
            }
            else if(mstk[mid]<num){
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        Arrays.sort(mstk);
    }

    public int peek() {
        // Returns top element of the Stack
        if(s==-1){
            return -1;
        }
        return stk[s];
    }

    boolean isEmpty() {
        // Check if the stack is empty
        if(s==-1){
            return true;
        }
        else{
            return false;
        }
    }

    public int getMin() {
        // Finds minimum element of Stack
        if(s==-1){
            return -1;
        }
        //if we need to retrive the element in O(1) time
        //then the minimum number should be maintained at the top of a min stack
        return mstk[0];
    }
}