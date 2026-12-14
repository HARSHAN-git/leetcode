//https://www.geeksforgeeks.org/problems/surpasser-count0615/1
//this question is the brother of count inversion ->https://github.com/HARSHAN-git/leetcode/blob/main/Sorting_Searching/Count%20Inversions(merge%20sort).java
//you can either use the count inversions using merge sort or by using fenwick tree algorithm
//i am gonna choose merge sort cause i have already done it
import java.util.*;
class Solution {
    class Node {
        int val;
        int index;
        Node(int val, int index) {
            this.val = val;
            this.index = index;
        }
    }
    int[] ans; //answer array to store the elements greater than them to the right
    //given fun
    ArrayList<Integer> findSurpasser(int[] arr) {
        int n = arr.length;
        ans = new int[n];
        Node[] nums = new Node[n];
        for (int i = 0; i < n; i++) {
            nums[i] = new Node(arr[i], i);
        }
        mergeSort(nums, 0, n - 1);
        ArrayList<Integer> res = new ArrayList<>();
        for (int x : ans) {
            res.add(x);
        }
        return res;
    }
    
    void mergeSort(Node[] arr, int l, int r) {
        if (l >= r) return;

        int m = l + (r - l) / 2;

        mergeSort(arr, l, m);
        mergeSort(arr, m + 1, r);

        merge(arr, l, m, r);
    }

    void merge(Node[] arr, int l, int m, int r) {
        //be carefull here
        int n1 = m - l + 1;
        int n2 = r - m;
        
        //create a copy of left and right arrays
        Node[] left = new Node[n1];
        Node[] right = new Node[n2];
        for (int i = 0; i < n1; i++) {
            left[i] = arr[l + i];
        }
        for (int i = 0; i < n2; i++) {
            right[i] = arr[m + 1 + i];
        }
        
        //compare the arrays and place the smallest element in the original array
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) { //yeah ind of original arr is initially the left ind
            if (left[i].val < right[j].val) {
                // *All remaining right elements are greater
                ans[left[i].index] += n2 - j; 

                arr[k++] = left[i++];
            }else {
                arr[k++] = right[j++];
            }
        }

        while (i < n1) {
            arr[k++] = left[i++];
        }

        while (j < n2) {
            arr[k++] = right[j++];
        }
    }
}
/*
//we gotta optimize this some how - TC = O(N^2)
class Node{
    int val;
    Node next=null;
    Node(int val){
        this.val=val;
    }
}
class Solution {
    ArrayList<Integer> findSurpasser(int[] arr) {
        ArrayList<Integer> res=new ArrayList<Integer>();
        //since we are coming from right to left we need a stack to build res
        Stack<Integer> stk=new Stack<>();
        Node head=new Node(0);
        for(int i=arr.length-1;i>=0;i--){ //come from last like in "next greater element"
            Node node=new Node(arr[i]);
            place(head,node);
            //lets see how many elements are greater than this element
            int c=count(node);
            stk.push(c);
        }
        while(!stk.isEmpty()){
            res.add(stk.pop());
        }
        return res;
    }
    void place(Node head,Node node){
        Node temp=head;
        while(temp.next!=null && temp.next.val<node.val){
            temp=temp.next;
        }
        //place the element here
        node.next=temp.next;
        temp.next=node;
    }
    //fun to find the no of greater elements after the curr element
    int count(Node node){
        int c=0;
        Node temp=node;
        while(temp.next!=null){
            c++;
            temp=temp.next;
        }
        return c;
    }
}

//removed the count fun but still TC = O(N^2)
class Node{
    int val;
    Node next=null;
    Node(int val){
        this.val=val;
    }
}
class Solution {
    int size=0;
    ArrayList<Integer> findSurpasser(int[] arr) {
        ArrayList<Integer> res=new ArrayList<Integer>();
        //since we are coming from right to left we need a stack to build res
        Stack<Integer> stk=new Stack<>();
        Node head=new Node(0);
        for(int i=arr.length-1;i>=0;i--){ //come from last like in "next greater element"
            Node node=new Node(arr[i]);
            int offset=place(head,node); //it also returns the offset
            //lets see how many elements are greater than this element
            int c=size-offset;
            stk.push(c);
            size++;
        }
        while(!stk.isEmpty()){
            res.add(stk.pop());
        }
        return res;
    }
    int place(Node head,Node node){
        Node temp=head;
        int count=0;
        while(temp.next!=null && temp.next.val<node.val){
            temp=temp.next;
            count++;
        }
        //place the element here
        node.next=temp.next;
        temp.next=node;
        return count;
    }
    //removed the count function -> cause the count takes too much time 
}
The actual optimization trick
We need a data structure that supports two operations efficiently:
1. Insert an element into its sorted position.
2. Find how many elements are smaller or greater than it.
Both operations should ideally take O(log N).

Two popular approaches:
- Fenwick Tree (BIT)
- Merge Sort-based counting

Your size - offset idea is correct. We just need a better data structure to calculate that offset efficiently.

if you have time then learn these ideas and implement
*/