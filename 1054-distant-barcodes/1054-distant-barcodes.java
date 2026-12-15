class Solution {
    public class pair{
        int ind;
        int val;
        public pair(int ind,int val){
            this.ind=ind;
            this.val=val;
        }
    }
    public int[] rearrangeBarcodes(int[] arr) {
        List<Integer>ll=new ArrayList<>();
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->b.val-a.val);
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            if(hm.containsKey(curr)){
                hm.put(curr,hm.get(curr)+1);
            }else{
                hm.put(curr,1);
            }
        }
        for(Integer it:hm.keySet()){
            pq.add(new pair(it,hm.get(it)));
        }
        while(!pq.isEmpty()){
            pair p=pq.poll();
            int value=p.ind;
            int time=p.val;
            int prev=ll.size()>=1?ll.get(ll.size()-1):-1;
            if(prev==value){
               pair pm=pq.poll();
               int valu=pm.ind;
               int times=pm.val;
               ll.add(valu);
               if(times>1){
                pq.add(new pair(valu,times-1));
               }
               pq.add(new pair(value,time));
            }else{
                ll.add(value);
                if(time>1){
                    pq.add(new pair(value,time-1));
                }
            } 
        }
        int op[]=new int[ll.size()];
        for(int i=0;i<ll.size();i++){
            op[i]=ll.get(i);
        }
        return op;
    }
}