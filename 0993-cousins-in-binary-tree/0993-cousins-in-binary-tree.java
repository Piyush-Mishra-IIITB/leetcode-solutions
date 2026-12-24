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
    public boolean isCousins(TreeNode root, int x, int y) {
        int val=depth(root,x);
        int val2=depth(root,y);
        if(val==val2){
            if(parent(root,x,-1)!=parent(root,y,-1)){
                return true;
            }
        }
        return false;
    }
    public int depth(TreeNode root,int x){
        if(root==null){
            return Integer.MIN_VALUE/2;
        }
        if(root.val==x){
            return 1;
        }
        return Math.max(depth(root.left,x),depth(root.right,x))+1;
    }
    public int parent(TreeNode root,int x,int p){
         if(root==null){
            return -1;
         }
          if(root.left==null && root.right==null && root.val!=x){
            return -1;
          }
          if(root.val==x){
            return p;
          }
          int a=parent(root.left,x,root.val);
          int b=parent(root.right,x,root.val);
          if(a>b){
            return a;
          }
          return b;
    }
}