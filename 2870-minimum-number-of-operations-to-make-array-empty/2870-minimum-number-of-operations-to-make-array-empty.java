class Solution {
    public int minOperations(int[] arr) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            if(hm.containsKey(curr)){
                hm.put(curr,hm.get(curr)+1);
            }else{
                hm.put(curr,1);
            }
        }
        int op=0;
        for(Integer it:hm.keySet()){
              int val=hm.get(it);
              while(val>=7){
                 val-=3;
                 op++;
              }
              if(val<2){
                return -1;
              }
              else if(val==2||val==3){
                op++;
              }
              else if(val==4 || val==5 || val==6){
                op+=2;
              }
        }
        return op;
    }
}