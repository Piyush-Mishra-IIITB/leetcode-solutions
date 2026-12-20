class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<Integer>ll=new ArrayList<>();
        List<List<Integer>>op=new ArrayList<>();
        helper(0,nums,ll,op);
        return op;
    }
    public void helper(int ind,int arr[],List<Integer>ll,List<List<Integer>>op){
        
        if(ll.size()>=2){
            op.add(new ArrayList<>(ll));
        }
        if(ind==arr.length){
            return;
        }
        HashSet<Integer>hs=new HashSet<>();
        for(int i=ind;i<arr.length;i++){
            if(hs.contains(arr[i])){
                continue;
            }
            if(ll.size()==0 || ll.get(ll.size()-1)<=arr[i]){
                ll.add(arr[i]);
                hs.add(arr[i]);
                helper(i+1,arr,ll,op);
                ll.remove(ll.size()-1);
            }
        }
    }
}