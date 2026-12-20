class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
        helper(op,ll,1,n,k);
        return op;
    }
    public void helper(List<List<Integer>>op,List<Integer>ll,int ind,int targ,int k){
        if(targ==0){
            if(ll.size()==k){
                 op.add(new ArrayList<>(ll));
            }
            return;
        }
        if(ind>9){
            return;
        }
        if(ind<9){
            helper(op,ll,ind+1,targ,k);
        }
        if(ind<=targ && ll.size()<k){
            ll.add(ind);
            int newt=targ-ind;
            helper(op,ll,ind+1,newt,k);
            ll.remove(ll.size()-1);
        }
    }
}