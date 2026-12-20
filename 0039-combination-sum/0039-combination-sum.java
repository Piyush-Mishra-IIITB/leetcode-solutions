class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        Arrays.sort(arr);
        List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
       helper(op,ll,arr,0,target);
       return op;
    }
    public void helper(List<List<Integer>>op,List<Integer>ll,int arr[],int ind,int targ){
        if(targ==0){
            op.add(new ArrayList<>(ll));
            return;
        }
         if(ind<arr.length && arr[ind]>targ){
            return;
         }
         if(ind<arr.length-1){
              helper(op,ll,arr,ind+1,targ);
         }
         if(targ>=arr[ind]){
            ll.add(arr[ind]);
            int newt=targ-arr[ind];
            helper(op,ll,arr,ind,newt);
            ll.remove(ll.size()-1);
        }
        
    }
}