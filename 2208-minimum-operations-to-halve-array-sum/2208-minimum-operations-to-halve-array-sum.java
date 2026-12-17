class Solution {
    public int halveArray(int[] arr) {
        double sum=0;
        PriorityQueue<Double>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
           pq.add((double)arr[i]);
           sum+=arr[i];
        }
        double targ=sum/2.0;
        int op=0;
        while(sum>targ){
            op++;
            double top=pq.poll();
            sum-=top/2.0;
            pq.add(top/2.0);
        }
        return op;

    }
}