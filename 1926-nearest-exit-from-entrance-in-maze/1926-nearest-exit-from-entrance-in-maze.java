class Solution {
    public class pair{
        int i;
        int j;
        int moves;
        boolean first;
        public pair(int i,int j,int moves,boolean first){
            this.i=i;
            this.j=j;
            this.moves=moves;
            this.first=first;
        }
    }
    public int nearestExit(char[][] grid, int[] en) {
        Queue<pair>qq=new LinkedList<>();
        qq.add(new pair(en[0],en[1],0,true));
        grid[en[0]][en[1]]='+';
        int n=grid.length;
        int m=grid[0].length;
        int mv[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                mv[i][j]=Integer.MAX_VALUE;
            }
        }
        while(!qq.isEmpty()){
              pair p=qq.poll();
              int r=p.i;
              int c=p.j;
              int mo=p.moves;
              boolean valid=p.first;
              if((valid==false) && ((r==0) || (c==0) || (r==grid.length-1) || (c==grid[0].length-1))){
                return mo;
              }
              if(mo>mv[r][c]){
                continue;
              }

              if(r+1<n){
                  if(grid[r+1][c]=='.' && (mv[r+1][c]>mo+1)){
                    mv[r+1][c]=mo+1;
                    qq.add(new pair(r+1,c,mo+1,false));
                  }
              }
              if(r-1>=0){
                  if(grid[r-1][c]=='.' && (mv[r-1][c]>mo+1)){
                    mv[r-1][c]=mo+1;
                    qq.add(new pair(r-1,c,mo+1,false));
                  }
              }
              if(c+1<m){
                  if(grid[r][c+1]=='.'&& (mv[r][c+1]>mo+1)){
                    mv[r][c+1]=mo+1;
                    qq.add(new pair(r,c+1,mo+1,false));
                  }
              }
              if(c-1>=0){
                  if(grid[r][c-1]=='.'&& (mv[r][c-1]>mo+1)){
                    mv[r][c-1]=mo+1;
                    qq.add(new pair(r,c-1,mo+1,false));
                  }
              }
        }
        return -1;
    }
}