class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean vis[][] = new boolean[n][m];

        // First row
        for(int i = 0; i < m; i++) {
            if(!vis[0][i] && grid[0][i] == 1) {
                helper(grid, 0, i, vis);
            }
        }

        // First column
        for(int i = 0; i < n; i++) {
            if(!vis[i][0] && grid[i][0] == 1) {
                helper(grid, i, 0, vis);
            }
        }

        // Last row
        for(int i = 0; i < m; i++) {
            if(!vis[n-1][i] && grid[n-1][i] == 1) {
                helper(grid, n-1, i, vis);
            }
        }

        // Last column
        for(int i = 0; i < n; i++) {
            if(!vis[i][m-1] && grid[i][m-1] == 1) {
                helper(grid, i, m-1, vis);
            }
        }

        // Count remaining land cells
        int count = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1 && !vis[i][j]) {
                    count++;
                }
            }
        }

        return count;
    }

    public void helper(int grid[][], int i, int j, boolean vis[][]) {
        if(i < 0 || i >= grid.length ||
           j < 0 || j >= grid[0].length ||
           vis[i][j] || grid[i][j] == 0) {
            return;
        }

        vis[i][j] = true;

        helper(grid, i+1, j, vis);
        helper(grid, i-1, j, vis);
        helper(grid, i, j+1, vis);
        helper(grid, i, j-1, vis);
    }
}