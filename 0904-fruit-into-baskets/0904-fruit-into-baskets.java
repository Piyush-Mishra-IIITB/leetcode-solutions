class Solution {
    public int totalFruit(int[] arr) {
       HashMap<Integer,Integer>hm=new HashMap<>();
       int start=0;
       int length=0;
       for(int i=0;i<arr.length;i++){
           int curr=arr[i];
           if(hm.containsKey(curr)){
            hm.put(curr,hm.get(curr)+1);
           }else{
            hm.put(curr,1);
           }
           while(hm.size()>2){
                int val=arr[start];
                int vol=hm.get(val);
                hm.remove(val);
                if(vol>1){
                    hm.put(val,vol-1);
                }
                start++;
           }
           length=Math.max(length,i-start+1);
       }
       return length;
    }
}