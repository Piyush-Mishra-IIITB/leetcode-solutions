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
    public int minDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        return min(root);
    }
    public int min(TreeNode root){
        if(root.left==null && root.right==null){
            return 1;
        }
        int lh=root.left!=null ? min(root.left):Integer.MAX_VALUE;
        int rh=root.right!=null ? min(root.right):Integer.MAX_VALUE;
        return Math.min(lh,rh)+1;
    }
}