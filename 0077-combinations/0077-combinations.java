class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<Integer>ll=new ArrayList<>();
        List<List<Integer>>op=new ArrayList<>();
        HashSet<Integer>hs=new HashSet<>();
        helper(op,ll,n,k,hs,1);
        return op;
    }
    public void helper(List<List<Integer>>op,List<Integer>ll,int n,int k,HashSet<Integer>hs,int ind){
        if(ll.size()==k){
            op.add(new ArrayList<>(ll));
        }

        for(int i=ind;i<=n;i++){
            if(hs.contains(i)==false){
                hs.add(i);
                ll.add(i);
                helper(op,ll,n,k,hs,i+1);
                hs.remove(i);
                ll.remove(ll.size()-1);
            }
        }
    }
}