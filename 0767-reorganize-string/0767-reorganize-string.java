class Solution {
    public class pair{
        char curr;
        int val;
        public pair(char curr,int val){
            this.curr=curr;
            this.val=val;
        }
    }
    public String reorganizeString(String s) {
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
             char curr=s.charAt(i);
             if(hm.containsKey(curr)){
                hm.put(curr,hm.get(curr)+1);
             }else{
                hm.put(curr,1);
             }
        }
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->b.val-a.val);
        for(Character c:hm.keySet()){
            pq.add(new pair(c,hm.get(c)));
        }
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty()){
             pair p=pq.poll();
             int m=p.val;
             char c=p.curr;
             char prev=sb.length()==0 ? ' ':sb.charAt(sb.length()-1);
             if(prev==c && pq.isEmpty()){
                return "";
             }
             if(prev==c && pq.isEmpty()==false){
             pair ppq=pq.poll();
             int mm=ppq.val;
             char cc=ppq.curr;
             sb.append(cc);
             if(mm>1){
                pq.add(new pair(cc,mm-1));
             }
              pq.add(new pair(c,m));
             }
             if(prev!=c){
                sb.append(c);
                if(m>1){
                    pq.add(new pair(c,m-1));
                }
             }
        }
        return sb.toString();
    }
}