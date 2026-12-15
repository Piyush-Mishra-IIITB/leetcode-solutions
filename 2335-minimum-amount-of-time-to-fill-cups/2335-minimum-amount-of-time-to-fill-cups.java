class Solution {
    public int fillCups(int[] amount) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<amount.length;i++){
            if(amount[i]>0){
               pq.add(amount[i]);
            }
            
        }
        int c=0;
        while(pq.size()>1){
            c++;
            int a=pq.poll();
            int b=pq.poll();
            if(a>1){
                pq.add(a-1);
            }
            if(b>1){
                pq.add(b-1);
            }
        }
        if(pq.isEmpty()){
            return c;
        }
        return c+pq.peek();
    }
}