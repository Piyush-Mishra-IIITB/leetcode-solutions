
class Solution {

    public class pair {
        int i;
        int j;
        int curr;
        int cost;

        public pair(int i, int j, int curr, int cost) {
            this.i = i;
            this.j = j;
            this.curr = curr;
            this.cost = cost;
        }
    }

    int n, m;

    public int minCost(int[][] grid) {

        n = grid.length;
        m = grid[0].length;

        int dp[][] = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }

        dp[0][0] = 0;

        Queue<pair> qq = new LinkedList<>();
        qq.add(new pair(0, 0, grid[0][0], 0));

        while (!qq.isEmpty()) {

            pair p = qq.poll();

            int r = p.i;
            int c = p.j;
            int node = p.curr;
            int money = p.cost;

            if (money > dp[r][c]) continue;

            // Right: direction 1
            if (c + 1 < m) {

                int nm = money;

                if (node != 1) nm++;

                if (dp[r][c + 1] > nm) {
                    dp[r][c + 1] = nm;
                    qq.add(new pair(r, c + 1, grid[r][c + 1], nm));
                }
            }

            // Left: direction 2
            if (c - 1 >= 0) {

                int nm = money;

                if (node != 2) nm++;

                if (dp[r][c - 1] > nm) {
                    dp[r][c - 1] = nm;
                    qq.add(new pair(r, c - 1, grid[r][c - 1], nm));
                }
            }

            // Down: direction 3
            if (r + 1 < n) {

                int nm = money;

                if (node != 3) nm++;

                if (dp[r + 1][c] > nm) {
                    dp[r + 1][c] = nm;
                    qq.add(new pair(r + 1, c, grid[r + 1][c], nm));
                }
            }

            // Up: direction 4
            if (r - 1 >= 0) {

                int nm = money;

                if (node != 4) nm++;

                if (dp[r - 1][c] > nm) {
                    dp[r - 1][c] = nm;
                    qq.add(new pair(r - 1, c, grid[r - 1][c], nm));
                }
            }
        }

        return dp[n - 1][m - 1];
    }
}
