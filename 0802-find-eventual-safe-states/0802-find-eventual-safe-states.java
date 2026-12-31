class Solution {
    public List<Integer> eventualSafeNodes(int[][] arr) {
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            adj.add(new ArrayList<>());
        }
        int degree[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int curr=i;
            int a[]=arr[i];
            for(int j=0;j<a.length;j++){
                adj.get(a[j]).add(curr);
                degree[i]++;
            }
        }
        Queue<Integer>qq=new LinkedList<>();
        for(int i=0;i<arr.length;i++){
            if(degree[i]==0){
                qq.add(i);
            }
        }
        List<Integer>ll=new ArrayList<>();
        while(!qq.isEmpty()){
              int curr=qq.poll();
              ll.add(curr);
              for(Integer it:adj.get(curr)){
                  degree[it]--;
                  if(degree[it]==0){
                    qq.add(it);
                  }
              }
        }
        Collections.sort(ll);
        return ll;
    }
}