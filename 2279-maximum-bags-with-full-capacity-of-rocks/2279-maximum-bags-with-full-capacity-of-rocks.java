class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int add) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        int op=0;
        for(int i=0;i<rocks.length;i++){
              int req=capacity[i]-rocks[i];
              if(req==0){
                 op++;
              }else{
                 pq.add(req);
              }
        }
       
        while(!pq.isEmpty() && add>0){
            int curr=pq.poll();
            add-=curr;
            if(add>=0){
                op++;
            }
        }
        return op;
    }
}