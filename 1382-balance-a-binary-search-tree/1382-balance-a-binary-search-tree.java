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
    public TreeNode balanceBST(TreeNode root) {
        List<Integer>ll=new ArrayList<>();
        helper(root,ll);
        return helper2(ll,0,ll.size()-1);
    }
    public void helper(TreeNode root,List<Integer>ll){
        if(root==null){
            return;
        }
        helper(root.left,ll);
        ll.add(root.val);
        helper(root.right,ll);
    }
    public TreeNode helper2(List<Integer>ll,int st,int end){
        if(st>end){
            return null;
        }
        int mid=st+(end-st)/2;
        TreeNode root=new TreeNode(ll.get(mid));
        root.left=helper2(ll,st,mid-1);
        root.right=helper2(ll,mid+1,end);
        return root;
    }
}