class Solution {
    public long countBadPairs(int[] arr) {
        
        HashMap<Integer,Integer>hm=new HashMap<>();
        long op=0;
        for(int i=arr.length-1;i>=0;i--){
            int val=arr[i]-i;
            int hona=arr.length-i-1;
                op+=hona;
            if(hm.containsKey(val)){
                int kitniBekar=hm.get(val);
                op-=kitniBekar; 
            }
            if(hm.containsKey(val)){
                hm.put(val,hm.get(val)+1);
            }else{
                hm.put(val,1);
            }
        }
        return op;
    }
}