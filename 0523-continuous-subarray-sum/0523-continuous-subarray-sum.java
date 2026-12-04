class Solution {
    public boolean checkSubarraySum(int[] arr, int k) {
        HashMap<Integer,List<Integer>>hm=new HashMap<>();
        List<Integer>l=new ArrayList<>();
        l.add(-1);
        hm.put(0,l);
        int sum=0;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            sum+=curr;
            int rem=sum%k;
            if(hm.containsKey(rem)){
                List<Integer>ll=hm.get(rem);
                if(ll.size()>1){
                    return true;
                }else{
                    int val=ll.get(0);
                    if(Math.abs(val-i)>1){
                        return true;
                    }
                }
                ll.add(i);
                hm.put(rem,ll);
            }else{
                List<Integer>ll=new ArrayList<>();
                ll.add(i);
                hm.put(rem,ll);
            }
        }
        return false;
    }
}