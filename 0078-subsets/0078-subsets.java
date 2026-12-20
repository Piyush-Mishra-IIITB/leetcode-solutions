class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer>ll=new ArrayList<>();
        List<List<Integer>>op=new ArrayList<>();
        helper(0,nums,op,ll);
        return op;
    }
    public void helper(int ind,int arr[],List<List<Integer>>op,List<Integer>ll){
        if(ind==arr.length){
              op.add(new ArrayList<>(ll));
              return;
        }
      
        ll.add(arr[ind]);
        helper(ind+1,arr,op,ll);
        ll.remove(ll.size()-1);
        helper(ind+1,arr,op,ll);
    }
}