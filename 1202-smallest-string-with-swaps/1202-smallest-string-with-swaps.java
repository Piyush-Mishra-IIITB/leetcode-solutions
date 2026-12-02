
class Solution {
    List<List<Integer>> adj;
    boolean[] vis;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        adj = new ArrayList<>();
        vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> p : pairs) {
            int u = p.get(0);
            int v = p.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        char[] ans = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, s, indices, chars);

                Collections.sort(indices);
                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {
                    ans[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(ans);
    }

    void dfs(int node, String s, List<Integer> indices,
             List<Character> chars) {

        vis[node] = true;
        indices.add(node);
        chars.add(s.charAt(node));

        for (int next : adj.get(node)) {
            if (!vis[next]) {
                dfs(next, s, indices, chars);
            }
        }
    }
}
