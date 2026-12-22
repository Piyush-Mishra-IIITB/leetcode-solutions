class Solution {
    public boolean isPossibleDivide(int[] arr, int k) {
        Arrays.sort(arr);
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            pq.add(arr[i]);
            if(hm.containsKey(arr[i])){
                hm.put(arr[i],hm.get(arr[i])+1);
            }else{
                hm.put(arr[i],1);
            }
        }
        while(hm.size()>0){
              int top=pq.poll();
              System.out.println(top);
              if(hm.containsKey(top)==false){
                  continue;
              }else{
                   int t=hm.get(top);
                   hm.remove(top);
                   if(t>1){
                    hm.put(top,t-1);
                   }
                    
                   for(int i=top+1;i<top+k;i++){
                    
                      if(hm.containsKey(i)==false){
                        return false;
                      }else{
                        int gt=hm.get(i);
                        hm.remove(i);
                        if(gt>1){
                            hm.put(i,gt-1);
                        }
                      }
                }
              }
            
            
        }
        return true;
        

    }
}