class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean vis[]=new boolean[rooms.size()];
        vis[0]=true;
        Queue<Integer>qq=new LinkedList<>();
        for(int i=0;i<rooms.get(0).size();i++){
            int curr=rooms.get(0).get(i);
            vis[curr]=true;
            qq.add(curr);
        }
        while(!qq.isEmpty()){
              int curr=qq.poll();
              for(Integer c:rooms.get(curr)){
                      if(vis[c]==false){
                         qq.add(c);
                         vis[c]=true;
                   }
              }
        }
        for(int i=0;i<vis.length;i++){
            if(vis[i]==false){
                return false;
            }
        }
        return true;
    }
}