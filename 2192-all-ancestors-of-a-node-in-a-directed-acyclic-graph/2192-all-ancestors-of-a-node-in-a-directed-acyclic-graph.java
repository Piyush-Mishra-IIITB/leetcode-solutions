
class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Reverse the edges
        for (int i = 0; i < edges.length; i++) {

            int a = edges[i][0];
            int b = edges[i][1];

            adj.get(b).add(a);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            boolean vis[] = new boolean[n];

            Queue<Integer> qq = new LinkedList<>();

            qq.add(i);
            vis[i] = true;

            List<Integer> temp = new ArrayList<>();

            while (!qq.isEmpty()) {

                int node = qq.poll();

                for (Integer it : adj.get(node)) {

                    if (!vis[it]) {

                        vis[it] = true;

                        temp.add(it);

                        qq.add(it);
                    }
                }
            }

            Collections.sort(temp);
            ans.add(temp);
        }

        return ans;
    }
}
