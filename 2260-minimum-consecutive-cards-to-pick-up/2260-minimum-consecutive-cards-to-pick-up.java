class Solution {
    public int minimumCardPickup(int[] arr) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int op=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            if(hm.containsKey(curr)){
             op=Math.min(op,i-hm.get(curr)+1);
            }
            hm.put(curr,i);
        }
        return op==Integer.MAX_VALUE ? -1:op;
    }
}