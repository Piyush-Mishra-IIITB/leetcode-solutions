class Solution {
    public boolean possibleBipartition(int n, int[][] arr) {
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<arr.length;i++){
             int a[]=arr[i];
             adj.get(a[0]).add(a[1]);
             adj.get(a[1]).add(a[0]);
        }
        boolean vis[]=new boolean[n+1];
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                if(dfs(vis,adj,i,hm,0)){
                   return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(boolean vis[],List<List<Integer>>adj,int ind,HashMap<Integer,Integer>hm,int val){
        vis[ind]=true;
        hm.put(ind,val);
        for(Integer it:adj.get(ind)){
            if(!vis[it]){
                if(val==0){
                    if(dfs(vis,adj,it,hm,1)){
                        return true;
                    }
                }else{
                    if(dfs(vis,adj,it,hm,0)){
                        return true;
                    }
                }   
            }else{
                if(hm.get(it)==val){
                    return true;
                }
            }
        }
        return false;
    }
}