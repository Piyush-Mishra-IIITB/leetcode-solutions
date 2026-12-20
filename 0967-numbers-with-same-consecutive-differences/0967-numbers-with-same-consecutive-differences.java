class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
        for(int i=1;i<=9;i++){
              ll.add(i);
              helper(n,k,ll,op);
              ll.remove(ll.size()-1);
        }
        int ans[]=new int[op.size()];
        int i=0;
        for(List<Integer>l:op){
            int opp=0;
            for(Integer it:l){
                opp=opp*10+it;
            }
           ans[i]=opp;
           i++;
        }
        return ans;
    }
    public void helper(int n, int k,List<Integer>ll,List<List<Integer>>op){
        if(ll.size()==n){
            op.add(new ArrayList<>(ll));
            return;
        }

        for(int i=0;i<=9;i++){
            int p=ll.get(ll.size()-1);
            if(Math.abs(p-i)==k && ll.size()<n){
                ll.add(i);
                helper(n,k,ll,op);
                ll.remove(ll.size()-1);
            }
        }
    }
}