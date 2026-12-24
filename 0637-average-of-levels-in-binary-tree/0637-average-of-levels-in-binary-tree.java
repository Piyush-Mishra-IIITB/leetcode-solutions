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
    public List<Double> averageOfLevels(TreeNode root) {
         List<List<Integer>>op=new ArrayList<>();
       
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
        List<Double>ans=new ArrayList<>();
         if(root==null){
            return ans;
        }
        for(int i=0;i<op.size();i++){
            double sum=0;
            for(Integer it:op.get(i)){
              sum+=it;
            }
            sum=sum/op.get(i).size();
            ans.add(sum);
        }
        return ans;
    }
}