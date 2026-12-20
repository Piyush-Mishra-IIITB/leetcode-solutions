class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
         Arrays.sort(arr);
        List<List<Integer>>op=new ArrayList<>();
        List<Integer>ll=new ArrayList<>();
       helper(0,target,arr,ll,op);
       return op;
    }
    public void helper(int ind,int targ,int arr[],List<Integer>ll,List<List<Integer>>op){
        if(targ==0){
            op.add(new ArrayList<>(ll));
            return;
        }
        if(ind<arr.length && targ<arr[ind]){
            return;
        }
        for(int i=ind;i<arr.length;i++){
            if(i>ind && arr[i]==arr[i-1]){
                continue;
            }
            if(targ>=arr[i]){
                int newt=targ-arr[i];
                ll.add(arr[i]);
                helper(i+1,newt,arr,ll,op);
                ll.remove(ll.size()-1);
            }
        }
    }
}