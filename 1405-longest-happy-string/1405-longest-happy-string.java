class Solution {
    public class pair {
        char curr;
        int val;

        public pair(char curr, int val) {
            this.curr = curr;
            this.val = val;
        }
    }
    public String longestDiverseString(int pop, int q, int r) {
        StringBuilder sb=new StringBuilder();
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->b.val-a.val);
        if(pop>0){
            pq.add(new pair('a',pop));
        }
        if(q>0){
            pq.add(new pair('b',q));
        }
        if(r>0){
            pq.add(new pair('c',r));
        }
        int count=1;
        while(!pq.isEmpty()){
             pair p=pq.poll();
             char c=p.curr;
             int v=p.val;
             char prev=sb.length()==0 ? ' ':sb.charAt(sb.length()-1);
             if(prev==c){
                count++;
             }else{
                count=1;
             }
             if(count==3 && pq.size()>0){
                count=1;
                pair pp=pq.poll();
                char cc=pp.curr;
                int vv=pp.val;
                sb.append(cc);
                if(vv>1){
                    pq.add(new pair(cc,vv-1));
                }
                pq.add(new pair(c,v));
             }else if(count<3){
                sb.append(c);
                if(v>1){
                    pq.add(new pair(c,v-1));
                }
             }
        }
        return sb.toString();
    }
}