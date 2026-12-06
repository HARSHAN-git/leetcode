//https://www.geeksforgeeks.org/problems/implement-k-stacks-in-an-array/1
//we cannot use fixed positioning and divide the arr space for k stacks
//because it inefficient and it may waste spaces
//we should use space optimization and gambare
/*
We maintain three arrays:
1. arr[] → Stores the actual stack elements
2. top[] → Stores the index of the top element of each stack
3. next[] → Connects elements belonging to the same stack and also tracks free spaces
We also maintain:

- freeTop → Points to the first available free index in arr
*/
import java.util.*;
class kStacks {
    // main array to store elements
    private int[] arr; //to store the actual values
    int[] tops; //to store the top index for each stack
    int[] next; //to store the next ind of the curr ind;
    int freeind; //to store the curr free index
    public kStacks(int n, int k) {
        // initialize data structures for k stacks
        arr=new int[n];
        freeind=0; //duh the first index is free as of now
        tops=new int[k]; 
        Arrays.fill(tops,-1);
        next=new int[n];
        //lets note the next free positions
        for(int i=0;i<n-1;i++){
            next[i]=i+1; //initially the next free element is its neighbour
        }
        next[n-1]=-1; //the last element has no next element
    }

    public void push(int x, int i) {
        // push element x into stack i
        if(freeind==-1){ //arr is full
            return;
        }
        int index=freeind;
        freeind=next[index];
        next[index]=tops[i]; // Connect this element to the previous top
        arr[index]=x; //placed the element in the free index
        tops[i]=index; //the latestly placed element is the top element
    }

    public int pop(int i) {
        // pop element from stack i
        if(tops[i]==-1){
            return -1; //there are no elements in the curr stack
        }
        int index=tops[i];
        tops[i]=next[index];
        next[index]=freeind; //let the next free index for our curr index be already free space
        freeind=index; //now this index if freeed
        return arr[index];
    }
}