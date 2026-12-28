class Solution {
    public class pair{
        int i;
        int j;
        int time;
        public pair(int i,int j,int time){
            this.i=i;
            this.j=j;
            this.time=time;
        }
    }
    public int orangesRotting(int[][] grid) {
        Queue<pair>qq=new LinkedList<>();
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    qq.add(new pair(i,j,0));
                }
            }
        }
        int op=0;
        while(!qq.isEmpty()){
            pair p=qq.poll();
            int row=p.i;
            int col=p.j;
            int time=p.time;
            op=Math.max(op,time);
            if(row<grid.length-1 && grid[row+1][col]==1 && vis[row+1][col]==false){
                vis[row+1][col]=true;
                qq.add(new pair(row+1,col,time+1));
            }
            if(row-1>=0 && grid[row-1][col]==1 && vis[row-1][col]==false ){
                vis[row-1][col]=true;
                qq.add(new pair(row-1,col,time+1));
            }
            if(col-1>=0 && grid[row][col-1]==1 && vis[row][col-1]==false ){
                vis[row][col-1]=true;
                qq.add(new pair(row,col-1,time+1));
            }
            if(col<grid[0].length-1 && grid[row][col+1]==1 && vis[row][col+1]==false ){
                vis[row][col+1]=true;
                qq.add(new pair(row,col+1,time+1));
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==false && grid[i][j]==1){
                    return -1;
                }
            }
        }
        return op;
    }
}