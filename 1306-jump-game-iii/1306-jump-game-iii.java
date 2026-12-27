class Solution {
    public boolean canReach(int[] arr, int start) {
        Queue<Integer>qq=new LinkedList<>();
        boolean vis[]=new boolean[arr.length];
        qq.add(start);
        vis[start]=true;
        while(!qq.isEmpty()){
              int curr=qq.poll();
              if(arr[curr]==0){
                return true;
              }
              if(curr-arr[curr]>=0 && vis[curr-arr[curr]]==false){
                qq.add(curr-arr[curr]);
                vis[curr-arr[curr]]=true;
              }
              if(curr+arr[curr]<arr.length && vis[curr+arr[curr]]==false){
                qq.add(curr+arr[curr]);
                vis[curr+arr[curr]]=true;
              }
        }
        return false;
    }
}