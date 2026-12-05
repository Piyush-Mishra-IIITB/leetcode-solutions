class Solution {
    public int numSubarraysWithSum(int[] arr, int goal) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int sum=0;
        int op=0;
        hm.put(0,1);
        for(int i=0;i<arr.length;i++){
           sum+=arr[i];
           int find=sum-goal;
           if(hm.containsKey(find)){
                op+=hm.get(find);
           }
           if(hm.containsKey(sum)){
            hm.put(sum,hm.get(sum)+1);
           }else{
            hm.put(sum,1);
           }
        }
        return op;
    }
}