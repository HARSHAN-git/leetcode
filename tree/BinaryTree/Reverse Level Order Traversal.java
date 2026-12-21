/*https://www.geeksforgeeks.org/problems/reverse-level-order-traversal/1
Structure of a Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;
    public Node(int val) {
        data = val;
        left = right = null;
    }
}
*/
//we are going to use normal bfs cause morris postorder is a pain in the ass
import java.util.*;
class Solution {
    public List<Integer> reverseLevelOrder(Node root) {
        List<Integer> ans=new ArrayList<Integer>();
        if(root == null) return ans;
        Queue<Node> q = new LinkedList<>();
        Stack<Integer> stk = new Stack<>();
        q.add(root);
        //lets do a easy no brainer
        //first root and right and then left
        //so when we put it in stack the order becomes
        //left->right->root
        while(!q.isEmpty()){
            Node curr=q.poll();
            stk.push(curr.data);
            if(curr.right!=null){
                q.offer(curr.right);
            }
            if(curr.left!=null){
                q.offer(curr.left);
            }
        }
        while(!stk.isEmpty()){
            ans.add(stk.pop());
        }
        return ans;
    }
}
