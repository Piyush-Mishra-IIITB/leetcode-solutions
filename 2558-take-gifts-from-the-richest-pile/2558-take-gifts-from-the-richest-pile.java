class Solution {
    public long pickGifts(int[] arr, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
            pq.add(arr[i]);
        }
        while(k>0){
            int val=pq.poll();
            int nv=(int)Math.sqrt(val);
            pq.add((int)Math.floor(nv));
            k--;
        }
        long sum=0;
        while(!pq.isEmpty()){
               sum+=pq.poll();
        }
        return sum;
    }
}