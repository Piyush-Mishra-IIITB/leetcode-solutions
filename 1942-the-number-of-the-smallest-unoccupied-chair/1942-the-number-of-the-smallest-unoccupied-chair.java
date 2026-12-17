class Solution {
    public class pair{
        int ind;
        int t;
        public pair(int ind,int t){
            this.ind=ind;
            this.t=t;
        }
    }
    public int smallestChair(int[][] times, int tf) {
        PriorityQueue<Integer>free=new PriorityQueue<>();
        int tg=0;
        for(int i=0;i<times.length;i++){
            if(i==tf){
                tg=times[i][0];
            }
            free.add(i);
        }
        PriorityQueue<pair>busy=new PriorityQueue<>((a,b)->a.t-b.t);
        Arrays.sort(times,(a,b)->a[0]-b[0]);
        int time=0;
        for(int i=0;i<times.length;i++){
            while(!busy.isEmpty() &&time>=busy.peek().t){
                pair p=busy.poll();
                free.add(p.ind);
            }
            int curr[]=times[i];
            int a=curr[0];
            int p=curr[1];
            if(tg==a){
                 return free.poll();
            }
            busy.add(new pair(free.poll(),p));
            time=i<times.length-1?times[i+1][0]:time+1;
        }
        return -1;
    }
}