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
    public int sumNumbers(TreeNode root) {
      List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
        helper(root,ll,op);
        int ans=0;
        for(List<Integer>it:op){
            int curr=0;
            for(int i=0;i<it.size();i++){
                curr=curr*10+it.get(i);
            }
            ans+=curr;
        }
        return ans;
    }
    public void helper(TreeNode root,List<Integer>ll,List<List<Integer>>op){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null){
                ll.add(root.val);
                op.add(new ArrayList<>(ll));
                ll.remove(ll.size()-1);
                return;
        }
        ll.add(root.val);
        helper(root.left,ll,op);
        helper(root.right,ll,op);
        ll.remove(ll.size()-1);
    }
}