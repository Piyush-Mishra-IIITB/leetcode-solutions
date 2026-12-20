class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer>ll=new ArrayList<>();
        List<List<Integer>>op=new ArrayList<>();
        helper(0,nums,op,ll);
        return op;
    }
    public void helper(int ind,int arr[],List<List<Integer>>op,List<Integer>ll){
        op.add(new ArrayList<>(ll));
        for(int i=ind;i<arr.length;i++){
            if(i>ind && arr[i]==arr[i-1]){
                continue;
            }
            ll.add(arr[i]);
            helper(i+1,arr,op,ll);
            ll.remove(ll.size()-1);
        }
    }
}