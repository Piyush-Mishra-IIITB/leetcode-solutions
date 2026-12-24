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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>>op=new ArrayList<>();
        if(root==null){
            return op;
        }
        Queue<TreeNode>qq=new LinkedList<>();
        qq.add(root);
        while(!qq.isEmpty()){
            int size=qq.size();
            List<Integer>ll=new ArrayList<>();
            for(int i=0;i<size;i++){
                  TreeNode curr=qq.poll();
                  ll.add(curr.val);
                  if(curr.left!=null){
                    qq.add(curr.left);
                  }
                  if(curr.right!=null){
                    qq.add(curr.right);
                  }
            }
            op.add(ll);
        }
        List<List<Integer>>ans=new ArrayList<>();
        for(int i=op.size()-1;i>=0;i--){
            ans.add(op.get(i));
        }
        return ans;
    }
}