class Solution {
    public void solve(char[][] board) {
        int n=board.length;
        int m=board[0].length;
        boolean vis[][]=new boolean[n][m];
        for(int i=0;i<m;i++){
            if(vis[0][i]==false && board[0][i]=='O'){
                helper(board,0,i,vis);
            }
        }
        for(int i=0;i<n;i++){
            if(vis[i][0]==false && board[i][0]=='O'){
                helper(board,i,0,vis);
            }
        }
        for(int i=0;i<m;i++){
            if(vis[n-1][i]==false && board[n-1][i]=='O'){
                helper(board,n-1,i,vis);
            }
        }
        for(int i=0;i<n;i++){
            if(vis[i][m-1]==false && board[i][m-1]=='O'){
                helper(board,i,m-1,vis);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]){
                    board[i][j]='O';
                }else{
                    board[i][j]='X';
                }
            }
        }
        

    }
    public void helper(char grid[][],int i, int j,boolean vis[][]){
        if(i<0 || i>grid.length-1 || j<0 || j>grid[0].length-1 || vis[i][j] || grid[i][j]=='X'){
              return;
        }
        vis[i][j]=true;
        helper(grid,i+1,j,vis);
        helper(grid,i-1,j,vis);
        helper(grid,i,j+1,vis);
        helper(grid,i,j-1,vis);
    }
}