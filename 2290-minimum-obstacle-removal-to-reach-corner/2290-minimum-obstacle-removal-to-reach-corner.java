class Solution {
    public class pair{
        int i;
        int j;
        int cost;
        public pair(int i,int j,int cost){
            this.i=i;
            this.j=j;
            this.cost=cost;
        }
    }
    public int minimumObstacles(int[][] grid) {
        int n=grid.length;
       int  m=grid[0].length;
        Queue<pair>qq=new LinkedList<>();
        qq.add(new pair(0,0,0));
        int dist[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j]=Integer.MAX_VALUE;
            }
        }
        while(!qq.isEmpty()){
              pair p=qq.poll();
              int r=p.i;
              int c=p.j;
              int co=p.cost;
              if(dist[r][c]<co){
                continue;
              }
              if(r+1<n){
                  int nc=co;
                  if(grid[r+1][c]==1){
                    nc++;
                  }
                  if(dist[r+1][c]>nc){
                    dist[r+1][c]=nc;
                     qq.add(new pair(r+1,c,nc));
                  }
                  
              }
              if(r-1>=0){
                  int nc=co;
                  if(grid[r-1][c]==1){
                    nc++;
                  }
                   if(dist[r-1][c]>nc){
                    dist[r-1][c]=nc;
                     qq.add(new pair(r-1,c,nc));
                  }
              }
              if(c+1<m){
                  int nc=co;
                  if(grid[r][c+1]==1){
                    nc++;
                  }
                   if(dist[r][c+1]>nc){
                    dist[r][c+1]=nc;
                     qq.add(new pair(r,c+1,nc));
                  }
              }
              if(c-1>=0){
                  int nc=co;
                  if(grid[r][c-1]==1){
                    nc++;
                  }
                   if(dist[r][c-1]>nc){
                    dist[r][c-1]=nc;
                     qq.add(new pair(r,c-1,nc));
                  }
              }
        }
        return dist[n-1][m-1];
    }
}