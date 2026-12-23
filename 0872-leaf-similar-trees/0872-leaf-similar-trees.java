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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer>ll=new ArrayList<>();
        List<Integer>l=new ArrayList<>();
        helper(root1,ll);
        helper(root2,l);
        if(ll.size()!=l.size()){
            return false;
        }
        for(int i=0;i<ll.size();i++){
            System.out.println(l.get(i)+","+ll.get(i));
            if(ll.get(i).intValue()!=l.get(i).intValue()){  
                return false;
            }
        }
        return true;
    }
    public void helper(TreeNode root,List<Integer>ll){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null){
            ll.add(root.val);
            return;
        }
        helper(root.left,ll);
        helper(root.right,ll);
    }
}