class Solution {
    public class pair{
        char curr;
        int val;
        public pair(char curr,int val){
            this.curr=curr;
            this.val=val;
        }
    }
    public int minDeletion(String s, int k) {
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->a.val-b.val);
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)+1);
            }else{
                hm.put(ch,1);
            }
        }
        for(Character ch:hm.keySet()){
             pq.add(new pair(ch,hm.get(ch)));
        }
        int op=0;
        while(pq.size()>k){
              op+=pq.poll().val;
        }
        return op;
    }
}