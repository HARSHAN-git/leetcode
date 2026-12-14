//https://leetcode.com/problems/merge-k-sorted-lists/
 //hint min heap using priority queue
//instead of creating listnodes from the values in pq,why dont we store the actual listnodes
//this helps in reducing the space and time complexity
import java.util.*;
//ListNode is defined by leetcode itself
class ListNode{
     int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
//our actual solution:
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        for(ListNode ln:lists){
            if(ln==null){
                continue;
            }
            pq.offer(ln);
        }
        //lets create the resultant ListNode from the pq
        ListNode ans=new ListNode(0);
        ListNode curr=ans;
        while(!pq.isEmpty()){
            ListNode node=pq.poll();
            if(node.next!=null){
                pq.offer(node.next);
            }
            //a little tricky part here
            //we take the smallest node,if its a head then we push its next neighbouring node
            //into the heap to get it sorted
            curr.next=node;
            curr=curr.next;
        }
        return ans.next;
    }
}
//we take the values and create our own nodes instead of using the nodes themselfs
// class Solution {
//     public ListNode mergeKLists(ListNode[] lists) {
//         PriorityQueue<Integer> pq=new PriorityQueue<>();
//         for(ListNode ln:lists){
//             if(ln==null){
//                 continue;
//             }
//             ListNode curr=ln;
//             while(curr!=null){
//                 int val=curr.val;
//                 pq.offer(val);
//                 curr=curr.next;
//             }
//         }
//         //lets create the resultant ListNode from the pq
//         ListNode ans=new ListNode(0);
//         ListNode curr=ans;
//         while(!pq.isEmpty()){
//             ListNode node=new ListNode(pq.poll());
//             curr.next=node;
//             curr=curr.next;
//         }
//         return ans.next;
//     }
// }