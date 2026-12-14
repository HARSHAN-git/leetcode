//https://leetcode.com/problems/find-median-from-data-stream/
//use left as max heap (containing the lesser part) right as min heap (larger part)
//step1:give left
//step2:take from left
//step3:if left size smaller then give to left
import java.util.*;
class MedianFinder {
    PriorityQueue<Integer> left;
    PriorityQueue<Integer> right;
    public MedianFinder() {
        //max heap ->lesser part
        left=new PriorityQueue<>(Collections.reverseOrder());
        //min heap -> larger part
        right=new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        left.offer(num);
        // Move largest element from left to right
        right.offer(left.poll());
        // Balance the heaps
        if(left.size()<right.size()){
            left.offer(right.poll());
        }
    }
    
    public double findMedian() {
        if (left.size() > right.size()) {
            return left.peek();
        }
        else{ //if even
            return ((double)left.peek()+right.peek())/2;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */