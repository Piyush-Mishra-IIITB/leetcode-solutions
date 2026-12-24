/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public class pair{
        TreeNode curr;
        int dis;
        public pair(TreeNode curr,int dis){
            this.curr=curr;
            this.dis=dis;
        }
    }
    HashMap<TreeNode,TreeNode>hm;
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        hm=new HashMap<>();
        helper(root, null);
        HashSet<TreeNode>hs=new HashSet<>();
        Queue<pair>qq=new LinkedList<>();
        qq.add(new pair(target,0));
        List<Integer>ll=new ArrayList<>();
        hs.add(target);
        while(!qq.isEmpty()){
             pair p=qq.poll();
             TreeNode cur=p.curr;
             int d=p.dis;
             if(p.dis==k){
                ll.add(cur.val);
             }

             if(cur.left!=null && hs.contains(cur.left)==false){
                hs.add(cur.left);
                qq.add(new pair(cur.left,d+1));
             }
             if(cur.right!=null && hs.contains(cur.right)==false){
                hs.add(cur.right);
                qq.add(new pair(cur.right,d+1));
             }
              TreeNode par=hm.get(cur);
             if(par!=null && hs.contains(par)==false){
                hs.add(par);
                qq.add(new pair(par,d+1));
             }
        }
        return ll;
    }
   public void helper(TreeNode root, TreeNode par) {
    if(root == null) return;

    hm.put(root, par);

    helper(root.left, root);
    helper(root.right, root);
}
}