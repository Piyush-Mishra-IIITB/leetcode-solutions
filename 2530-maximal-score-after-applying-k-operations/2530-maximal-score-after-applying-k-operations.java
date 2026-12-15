class Solution {
    public long maxKelements(int[] arr, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
            pq.add(arr[i]);
        }
        long op=0;
        while(k>0){
             int a=pq.poll();
             op+=a;
             pq.add((a+2)/3);
             k--;
        }
        return op;
    }
}