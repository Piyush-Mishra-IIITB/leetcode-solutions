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
    public boolean hasPathSum(TreeNode root, int targ) {
        return helper(root,targ,0);
    }
    public boolean helper(TreeNode root,int targ,int curr){
        if(root==null){
            return false;
        }
        if(root.left==null && root.right==null){
            if(curr+root.val==targ){
                return true;
            }
            return false;
        }
        boolean a=helper(root.left,targ,curr+root.val);
        boolean b=helper(root.right,targ,curr+root.val);
        return a||b;
    }
}