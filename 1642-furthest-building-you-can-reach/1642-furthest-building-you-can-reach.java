class Solution {
    public int furthestBuilding(int[] arr, int bricks, int l) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        int pos=arr[0];
        for(int i=1;i<arr.length;i++){
               int req=arr[i]-pos;
               if(req>0){
                   pq.add(req);
                   if(pq.size()>l){
                      int min=pq.poll();
                      if(bricks>=min){
                         bricks-=min;
                      }else{
                        return i-1;
                      }
                   }
               }
               pos=arr[i];
        }
        return arr.length-1;
    }
}