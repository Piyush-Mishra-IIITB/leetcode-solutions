class Solution {
    public int[] findOrder(int n, int[][] arr) {
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
             adj.add(new ArrayList<>());
        }
        Queue<Integer>qq=new LinkedList<>();
        int indegre[]=new int[n];
        for(int i=0;i<arr.length;i++){
            int a[]=arr[i];
            int u=a[0];
            int v=a[1];
            adj.get(v).add(u);
            indegre[u]++;
        }
        for(int i=0;i<n;i++){
            if(indegre[i]==0){
                qq.add(i);
            }
        }
        List<Integer>ll=new ArrayList<>();
        while(!qq.isEmpty()){
            int curr=qq.poll();
            ll.add(curr);
            for(Integer it:adj.get(curr)){
                indegre[it]--;
                if(indegre[it]==0){
                    qq.add(it);
                }
            }
        }
        
        if(ll.size()!=n){
            return new int[0];
        }
        int op[]=new int[ll.size()];
        for(int i=0;i<ll.size();i++){
            op[i]=ll.get(i);
        }
        return op;
    }
}