class Solution {
    public class pair{
        char curr;
        int times;
        public pair(char curr,int times){
            this.curr=curr;
            this.times=times;
        }
    }
    public class npair{
        char curr;
        int time;
        int rem;
        public npair(char curr,int time,int rem){
            this.curr=curr;
            this.time=time;
            this.rem=rem;
        }
    }
    public int leastInterval(char[] task, int n) {
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->b.times-a.times);
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<task.length;i++){
            char curr=task[i];
            if(hm.containsKey(curr)){
                hm.put(curr,hm.get(curr)+1);
            }else{
                hm.put(curr,1);
            }
        }
        for(Character chc:hm.keySet()){
            pq.add(new pair(chc,hm.get(chc)));
        }
        Queue<npair>qq=new LinkedList<>();
        int sec=0;
        int op=0;
        while(!pq.isEmpty() || !qq.isEmpty()){
            if(!qq.isEmpty() && qq.peek().rem==sec){
               
                npair np=qq.poll();
                pq.add(new pair(np.curr,np.time));
            }
            if(!pq.isEmpty()){
                 pair curOne=pq.poll();
                 int val=curOne.times;
                 if(val>1){
                    qq.add(new npair(curOne.curr,val-1,sec+n+1));
                 }
            }
            op++;
            sec++;
        }
        return op;
    }
}