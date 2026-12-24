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
    public TreeNode buildTree(int[] in, int[] p) {
        return helper(p,in,0,p.length-1,0,in.length-1);
    }
    public TreeNode helper(int p[],int in[],int s1,int e1,int s2,int e2){
        if(s1>e1 ||s2>e2){
            return null;
        }
        TreeNode root=new TreeNode(p[e1]);
        int ind=-1;
        for(int i=s2;i<=e2;i++){
             if(p[e1]==in[i]){
                ind=i;
                break;
             }
        }
        int lf=ind-s2;
        int rg=e2-ind;
        root.left=helper(p,in,s1,e1-rg-1,s2,ind-1);
        root.right=helper(p,in,s1+lf,e1-1,ind+1,e2);
        return root;
    }
}