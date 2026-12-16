class Solution {
    public class pair{
        int a;
        int b;
        float c;
        public pair(int a,int b,float c){
            this.a=a;
            this.b=b;
            this.c=c;
        }
    }
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        PriorityQueue<pair>pq=new PriorityQueue<>((m,n)->Float.compare(m.c,n.c));
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                pq.add(new pair(arr[i],arr[j],(float)arr[i]/arr[j]));
            }
        }
        while(k>1){
            pq.poll();
            k--;
        }
        int op[]=new int[2];
        op[0]=pq.peek().a;
        op[1]=pq.peek().b;
        return op;
    }
}