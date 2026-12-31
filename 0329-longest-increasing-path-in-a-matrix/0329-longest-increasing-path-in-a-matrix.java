class Solution {
    int n, m;
    Integer dp[][];

    public int longestIncreasingPath(int[][] arr) {
        n = arr.length;
        m = arr[0].length;

        dp = new Integer[n][m];

        int op = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                op = Math.max(op, helper(i, j, arr));
            }
        }

        return op;
    }

    public int helper(int i, int j, int arr[][]) {
        if (i < 0 || i >= n || j < 0 || j >= m) {
            return 0;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int a = 0, b = 0, c = 0, d = 0;

        if (i + 1 < n && arr[i + 1][j] > arr[i][j])
            a = helper(i + 1, j, arr);

        if (i - 1 >= 0 && arr[i - 1][j] > arr[i][j])
            b = helper(i - 1, j, arr);

        if (j + 1 < m && arr[i][j + 1] > arr[i][j])
            c = helper(i, j + 1, arr);

        if (j - 1 >= 0 && arr[i][j - 1] > arr[i][j])
            d = helper(i, j - 1, arr);

        return dp[i][j] = 1 + Math.max(a, Math.max(b, Math.max(c, d)));
    }
}