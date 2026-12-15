class Solution {
   
    public class pair {
        int a;
        int val;

        public pair(int a, int val) {
            this.a=a;
            this.val = val;
        }
    }
    public int minSetSize(int[] arr) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int c=arr[i];
            if(hm.containsKey(c)){
                hm.put(c,hm.get(c)+1);
            }else{
                hm.put(c,1);
            }
        }
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->b.val-a.val);
        for(Integer it:hm.keySet()){
            pq.add(new pair(it,hm.get(it)));
        }
        int length=arr.length;
        int req=length/2;
        int count=0;
        while(length>req){
            count++;
             pair p=pq.poll();
             int a=p.val;
             length-=a;
        }
       return count;
    }
}