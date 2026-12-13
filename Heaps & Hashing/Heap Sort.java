//https://www.geeksforgeeks.org/problems/heap-sort/1
/*
you are gonna learn ,how to represent binary tree in an array
and remember these formulas:

to find:
parent node:    (ind-1)/2
left child:     ind*2+1
right child:    ind*2+2

to find siblings:
even ind:   i-1 //left sibling
odd ind:    i+1 //right sibling

to find the parent of a child node:
parent of a child : i/2-1

we are gonna use max heap (kind like sorted binary tree in desc)
where the parent nodes are always greater than the child ones
by using the mvp heapify (recursive method)

steps:
-we create a max heap from the arr consisting of only parents at first
-we gotta maintain the the max heap property while constructing
-after doing max heap we will swap the root with the last node
-in arr terms,first element with the last
-since the last element is the largest(its now in sorted order)
-so decrease the size of the arr and do this for the remaining elements
*/
class Solution {
    public void heapSort(int arr[]) {
        int n=arr.length;
        //construct our max heap where each parent is greater than its children
        for(int i=n/2-1;i>=0;i--){ //the parents are the first n/2-1 elements if we tried to construct a max heap using the given arr
            heapify(arr,n,i); //processing for each parent node
        }
        //now the initial heap is done,lets swap the root with the last element
        //and dont forget to maintain the max heap propertiy using heapify
        for(int i=n-1;i>0;i--){ //until a single element remains
            //swap
            int temp=arr[0]; //root
            arr[0]=arr[i]; //last element
            arr[i]=temp;
            
            // Restore heap property
            heapify(arr,i,0); //
        }
    }
    public void heapify(int[] arr,int n,int par){ //n=size
        //lets find the largest element among parent,left and right childs
        //and place swap the element if its greater then that of the parent
        int largest=par; //let par be the initial largest
        int left=2*par+1; //left child index
        int right=2*par+2; //right child index
        //if the elements are within bound then access them
        if(left<n && arr[left]>arr[largest]){
            largest=left;
        }
        if(right<n && arr[right]>arr[largest]){
            largest=right;
        }
        
        //swap if the parent with the largest element
        if(largest!=par){
            int temp=arr[par];
            arr[par]=arr[largest];
            arr[largest]=temp;
            //continue recursively
            heapify(arr,n,largest); //gonna correct the childs of the one that is the largest
        }
    }
}