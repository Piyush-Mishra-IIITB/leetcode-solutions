class Solution {
    public int longestSubarray(int[] arr, int limit) {
        
        TreeMap<Integer,Integer>tm=new TreeMap<>();
        int start=0;
        int length=1;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
                if(tm.containsKey(curr)){
                    tm.put(curr,tm.get(curr)+1);
                }else{
                    tm.put(curr,1);
                }
            while(Math.abs(tm.firstKey()-tm.lastKey())>limit){
                int val=arr[start];
                int vol=tm.get(val);
                tm.remove(val);
                if(vol>1){
                    tm.put(val,vol-1);
                }
                start++;
            }
            length=Math.max(length,i-start+1);
        }
        return length;
    }
}