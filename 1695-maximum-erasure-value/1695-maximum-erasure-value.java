class Solution {
    public int maximumUniqueSubarray(int[] arr) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int sum=0;
        int op=0;
        int start=0;
        for(int i=0;i<arr.length;i++){     
         int curr=arr[i];
          sum+=curr;
          if(hm.containsKey(curr)){
            hm.put(curr,hm.get(curr)+1);
          }else{
             hm.put(curr,1);
          }
          while(hm.size()<i-start+1){
              sum-=arr[start];
              int val=hm.get(arr[start]);
              hm.remove(arr[start]);
              if(val>1){
                  hm.put(arr[start],val-1);
              }
              start++;
          }
          op=Math.max(sum,op);
        }
        return op;
    }
}