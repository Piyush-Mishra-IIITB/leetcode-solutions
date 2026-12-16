class Solution {
    public class pair{
        int ind;
        int times;
        public pair(int ind,int times){
            this.ind=ind;
            this.times=times;
        }
    }
    public int[] topKFrequent(int[] arr, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
             int curr=arr[i];
             if(hm.containsKey(curr)){
                hm.put(curr,hm.get(curr)+1);
             }else{
                hm.put(curr,1);
             }
        }
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->b.times-a.times);
        for(Integer it:hm.keySet()){
                pq.add(new pair(it,hm.get(it)));
        }
        int ans[]=new int[k];
        int i=0;
        while(!pq.isEmpty() && k>0){
              ans[i]=pq.poll().ind;
              i++;
              k--;
        }
        return ans;
    }
}