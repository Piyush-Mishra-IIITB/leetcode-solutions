class Solution {
    public int subarraySum(int[] arr, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        hm.put(0,1);
        int sum=0;
        int op=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            int find=sum-k;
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