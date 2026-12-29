class Solution {
    int n;
    int m;
    public boolean containsCycle(char[][] grid) {
        n=grid.length;
        m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
        for(int i=0;i<n;i++){
             for(int j=0;j<m;j++){
                 if(vis[i][j]==false){
                     if(helper(vis,grid,i,j,-1,-1,grid[i][j])){
                        return true;
                     }
                 }
             }
        }
        return false;
    }
    public boolean helper(boolean vis[][],char grid[][],int i,int j,int pa,int pb,char value){
        if(i<0 || i>=n || j<0 || j>=m || grid[i][j]!=value){
            return false;
        }
        if(vis[i][j]){
            return true;
        }
        vis[i][j]=true;
        vis[i][j] = true;

if (!(i+1 == pa && j == pb) &&
    helper(vis, grid, i+1, j, i, j, value)) return true;

if (!(i-1 == pa && j == pb) &&
    helper(vis, grid, i-1, j, i, j, value)) return true;

if (!(i == pa && j+1 == pb) &&
    helper(vis, grid, i, j+1, i, j, value)) return true;

if (!(i == pa && j-1 == pb) &&
    helper(vis, grid, i, j-1, i, j, value)) return true;

return false;
    }
}