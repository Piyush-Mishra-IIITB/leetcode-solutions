class Solution {
    int count;
    public int maxAreaOfIsland(int[][] grid) {
        int op=0;
        boolean vis[][]=new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(vis[i][j]==false && grid[i][j]==1){
                    count=0;
                    helper(vis,grid,i,j);
                    op=Math.max(op,count);
                }
            }
        }
        return op;
    }
    public void helper(boolean vis[][],int grid[][],int i,int j){
        if(i<0 || i>=vis.length || j<0 || j>=vis[0].length || grid[i][j]==0 || vis[i][j]){
            return;
        }
        count++;
        vis[i][j]=true;
         helper(vis,grid,i,j+1);
         helper(vis,grid,i,j-1);
         helper(vis,grid,i+1,j);
         helper(vis,grid,i-1,j);
    }
}