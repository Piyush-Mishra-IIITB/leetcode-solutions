class Solution {
    public class pair{
        int curr;
        int par;
        int col;
        public pair(int curr,int par,int col){
            this.curr=curr;
            this.par=par;
            this.col=col;
        }
    }
    public boolean isBipartite(int[][] graph) {
        List<List<Integer>>adj=new ArrayList<>();
        int n=graph.length;
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            int a[]=graph[i];
            for(int j=0;j<a.length;j++){
                int v=a[j];
                int u=i;
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
        }
        
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<n;i++){
            if(hm.containsKey(i)==false){
              Queue<pair>qq=new LinkedList<>();
              qq.add(new pair(i,-1,0));
               while(!qq.isEmpty()){
            pair p=qq.poll();
            int curr=p.curr;
            int par=p.par;
            int col=p.col;
            for(Integer it:adj.get(curr)){
                if(hm.containsKey(it)){
                    int val=hm.get(it);
                    if(val==col){
                        return false;
                    }
                }else{
                    int newCol=col==0?1:0;
                    hm.put(it,newCol);
                    qq.add(new pair(it,curr,newCol));
                }
            }
        }
        
            }
        }
        return true;
       
    }
}