/**https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import java.util.*;
class Solution {
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        //lets use BFS
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int count=0;
        while(!q.isEmpty()){
            count++;
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
        }
        return count;
    }
}
//you can also use recursion
/*
class Solution {
    public int maxDepth(TreeNode root) {
        if(root == null)
        return 0;

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return 1+Math.max(left,right);
    }
}
*/