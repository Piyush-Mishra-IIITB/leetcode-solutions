class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
        HashSet<Integer>hs=new HashSet<>();
        helper(hs,nums,ll,op);
        return op;
    }
    public void helper(HashSet<Integer>hs,int arr[],List<Integer>ll,List<List<Integer>>op){
      
       if(ll.size()==arr.length){
          op.add(new ArrayList<>(ll));
          return;
       }
       HashSet<Integer>currSet=new HashSet<>();
       for(int i=0;i<arr.length;i++){
          if(hs.contains(i)==false && currSet.contains(arr[i])==false){
            hs.add(i);
            ll.add(arr[i]);
            currSet.add(arr[i]);
            helper(hs,arr,ll,op);
            hs.remove(i);
            ll.remove(ll.size()-1);
          }
       }
    }
}