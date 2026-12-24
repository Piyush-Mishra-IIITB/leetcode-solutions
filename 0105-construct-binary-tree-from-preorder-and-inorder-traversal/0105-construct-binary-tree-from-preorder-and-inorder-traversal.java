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
    public TreeNode buildTree(int[] pr, int[] in) {
        return helper(pr,in,0,pr.length-1,0,in.length-1);
    }
    public TreeNode helper(int pr[],int in[],int s1,int e1,int s2,int e2){
        if(s1>e1 || s2>e2){
            return null;
        }
        TreeNode root=new TreeNode(pr[s1]);
        int ind=-1;
        for(int i=s2;i<=e2;i++){
            if(in[i]==pr[s1]){
                ind=i;
                break;
            }
        }
        int t=ind-s2;
        root.left=helper(pr,in,s1+1,s1+t,s2,ind-1);
        root.right=helper(pr,in,s1+t+1,e1,ind+1,e2);
        return root;
    }
}