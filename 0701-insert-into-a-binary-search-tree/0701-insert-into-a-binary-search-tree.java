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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null){
            TreeNode vl=new TreeNode(val);
            return vl;
        }
        helper(root,val);
        return root;
    }
    public void helper(TreeNode root,int val){
        if(root==null){
            return;
        }
        TreeNode vl=new TreeNode(val);
        if(root.left==null && root.val>val){
            root.left=vl;
        }
        if( root.right==null && root.val<val){
            root.right=vl;
        }
        if(root.val>val){
            helper(root.left,val);
        }else{
            helper(root.right,val);
        }
    }
}