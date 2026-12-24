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
    public List<List<Integer>> pathSum(TreeNode root, int targ) {
        List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
        helper(root,targ,0,ll,op);
        return op;
    }
    public void helper(TreeNode root,int targ,int sum,List<Integer>ll,List<List<Integer>>op){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null){
             if(root.val+sum==targ){
                ll.add(root.val);
                op.add(new ArrayList<>(ll));
                ll.remove(ll.size()-1);
             }
            return;
        }
        ll.add(root.val);
        helper(root.left,targ,sum+root.val,ll,op);
        helper(root.right,targ,sum+root.val,ll,op);
        ll.remove(ll.size()-1);
    }
}