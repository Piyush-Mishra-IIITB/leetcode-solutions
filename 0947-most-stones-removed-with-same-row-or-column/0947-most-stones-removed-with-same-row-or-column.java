class Solution {
    public int removeStones(int[][] arr) {
        int n = arr.length;
        boolean vis[] = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                components++;
                dfs(i, arr, vis);
            }
        }

        return n - components;
    }

    public void dfs(int node, int arr[][], boolean vis[]) {
        vis[node] = true;

        for (int i = 0; i < arr.length; i++) {
            if (!vis[i] &&
                (arr[node][0] == arr[i][0] ||
                 arr[node][1] == arr[i][1])) {

                dfs(i, arr, vis);
            }
        }
    }
}