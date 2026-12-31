
class Solution {
    public List<String> findAllRecipes(String[] rec, List<List<String>> ingr, String[] supplies) {

        int n = rec.length;

        HashMap<String, List<Integer>> adj = new HashMap<>();

        int degree[] = new int[n];

        // Build dependency graph
        for (int i = 0; i < n; i++) {

            for (String curr : ingr.get(i)) {

                adj.putIfAbsent(curr, new ArrayList<>());

                adj.get(curr).add(i);

                degree[i]++;
            }
        }

        Queue<String> qq = new LinkedList<>();

        for (String s : supplies) {
            qq.add(s);
        }

        List<String> ans = new ArrayList<>();

        while (!qq.isEmpty()) {

            String curr = qq.poll();

            if (!adj.containsKey(curr)) {
                continue;
            }

            for (int it : adj.get(curr)) {

                degree[it]--;

                if (degree[it] == 0) {

                    ans.add(rec[it]);

                    qq.add(rec[it]);
                }
            }
        }

        return ans;
    }
}
