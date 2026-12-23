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
    public boolean isCompleteTree(TreeNode root) {
        if(root==null){
            return true;
        }
        List<List<TreeNode>>op=new ArrayList<>();
        Queue<TreeNode>qq=new LinkedList<>();
        qq.add(root);
        while(!qq.isEmpty()){
               int size=qq.size();
               List<TreeNode>ll=new ArrayList<>();
               for(int i=0;i<size;i++){
                    TreeNode curr=qq.poll();
                    ll.add(curr);
                    if(curr!=null){
                        qq.add(curr.left);
                       qq.add(curr.right);
                    }    
               }
             op.add(ll);
        }
        boolean nul=false;
        for(List<TreeNode>l:op){
            for(int i=0;i<l.size();i++){
                if(l.get(i)==null){
                    nul=true;
                }
                else if(l.get(i)!=null && nul==true){
                    return false;
                }
            }
        }
        return true;
    }
}