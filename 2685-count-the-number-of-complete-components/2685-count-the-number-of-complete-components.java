
class Solution {
    int edgesCount = 0;
    int nodesCount = 0;

    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean vis[] = new boolean[n];
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                edgesCount = 0;
                nodesCount = 0;

                helper(adj, vis, i);

                int expected = nodesCount * (nodesCount - 1) / 2;

                if (edgesCount / 2 == expected) {
                    ans++;
                }
            }
        }

        return ans;
    }

    public void helper(List<List<Integer>> adj,
                       boolean vis[], int ind) {

        vis[ind] = true;
        nodesCount++;

        edgesCount += adj.get(ind).size();

        for (Integer it : adj.get(ind)) {
            if (!vis[it]) {
                helper(adj, vis, it);
            }
        }
    }
}
