
class Solution {

    public class pair {
        int i;
        int j;
        int dist;

        public pair(int i, int j, int dist) {
            this.i = i;
            this.j = j;
            this.dist = dist;
        }
    }

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        if (grid[0][0] == 1 || grid[n-1][m-1] == 1) {
            return -1;
        }

        boolean vis[][] = new boolean[n][m];

        Queue<pair> qq = new LinkedList<>();

        qq.add(new pair(0, 0, 1));
        vis[0][0] = true;

        int dr[] = {-1, -1, -1, 0, 0, 1, 1, 1};
        int dc[] = {-1, 0, 1, -1, 1, -1, 0, 1};

        while (!qq.isEmpty()) {

            pair p = qq.poll();

            int r = p.i;
            int c = p.j;
            int d = p.dist;

            if (r == n-1 && c == m-1) {
                return d;
            }

            for (int k = 0; k < 8; k++) {

                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nc >= 0 &&
                    nr < n && nc < m &&
                    grid[nr][nc] == 0 && !vis[nr][nc]) {

                    vis[nr][nc] = true;

                    qq.add(new pair(nr, nc, d + 1));
                }
            }
        }

        return -1;
    }
}
