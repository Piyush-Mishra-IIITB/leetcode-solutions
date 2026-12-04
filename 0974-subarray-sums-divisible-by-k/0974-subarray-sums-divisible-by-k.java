class Solution {
    public int subarraysDivByK(int[] arr, int k) {
        int sum=0;
        HashMap<Integer,Integer>hm=new HashMap<>();
        hm.put(0,1);
        int op=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];  
            int find=((sum % k) + k) % k;
            if(hm.containsKey(find)){
                op+=hm.get(find);
                hm.put(find,hm.get(find)+1);
            }else{
                hm.put(find,1);
            }
        }
        return op;
    }
}