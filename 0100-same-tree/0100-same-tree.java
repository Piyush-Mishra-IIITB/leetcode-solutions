
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null){
            return true;
        }else if(p!=null && q==null){
            return false;
        }else if(q!=null && p==null){
             return false;
        }
        int val=p.val;
        int val2=q.val;
        if(val!=val2){
            return false;
        }
        return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
    }
}