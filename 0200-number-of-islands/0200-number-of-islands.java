class Solution {
    public int numIslands(char[][] grid) {
        boolean vis[][]=new boolean[grid.length][grid[0].length];
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(vis[i][j]==false && grid[i][j]=='1'){
                    count++;
                    helper(vis,grid,i,j);
                }
            }
        }
        return count;
    }
    public void helper(boolean vis[][],char grid[][],int i,int j){
        if(i<0|| i>=vis.length || j<0 ||j>=vis[0].length || vis[i][j] || grid[i][j]=='0'){
            return;
        }
        vis[i][j]=true;
        helper(vis,grid,i+1,j);
        helper(vis,grid,i-1,j);
        helper(vis,grid,i,j+1);
        helper(vis,grid,i,j-1);
    }
}