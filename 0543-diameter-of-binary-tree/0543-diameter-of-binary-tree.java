/**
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
    int op=0;
    public int diameterOfBinaryTree(TreeNode root) {
        helper(root);
        return op-1;
    }
    public int helper(TreeNode root){
        if(root==null){
            return 0;
        }
        int rh=helper(root.left);
        int lh=helper(root.right);
        op=Math.max(op,lh+rh+1);
        return Math.max(rh,lh)+1;
    }
}