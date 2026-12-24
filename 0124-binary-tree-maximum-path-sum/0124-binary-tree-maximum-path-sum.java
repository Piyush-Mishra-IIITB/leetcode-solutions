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
    int ans=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        helper(root);
        return ans;
    }
    public int helper(TreeNode root){
        if(root==null){
            return 0;
        }
        int lh=helper(root.left);
        int rh=helper(root.right);
        int a=root.val;
        int b=a+lh+rh;
        int c=a+lh;
        int d=a+rh;
        ans=Math.max(ans,Math.max(a,Math.max(b,Math.max(c,d))));
        return Math.max(a,Math.max(c,d));
    }
}