/**https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * easy bfs but check the whole tree by using two pointers when the values are same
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
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        //do bfs
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                if(curr.val==subRoot.val){
                    if(same(curr,subRoot)){
                        return true;
                    }
                }
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
        }
        return false;
    }
    public boolean same(TreeNode p,TreeNode q){
        if(p==null || q==null){
            //if both are null then true else false
            return p==q;
        }
        if(p.val!=q.val){
            return false;
        }
        return same(p.left,q.left) && same(p.right,q.right);
    }
}