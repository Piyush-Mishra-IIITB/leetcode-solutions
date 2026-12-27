class Solution {
    public boolean validPath(int n, int[][] edges, int source, int dest) {
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int a[]=edges[i];
            int u=a[0];
            int v=a[1];
             adj.get(u).add(v);
              adj.get(v).add(u);
        }
        Queue<Integer>qq=new LinkedList<>();
        boolean vis[]=new boolean[n];
        qq.add(source);
        vis[source]=true;
        while(!qq.isEmpty()){
             int pk=qq.poll();
             if(pk==dest){
                return true;
             }
             for(Integer it:adj.get(pk)){
                if(vis[it]==false){
                    qq.add(it);
                    vis[it]=true;
                }
             }
        }
        return false;
    }
}