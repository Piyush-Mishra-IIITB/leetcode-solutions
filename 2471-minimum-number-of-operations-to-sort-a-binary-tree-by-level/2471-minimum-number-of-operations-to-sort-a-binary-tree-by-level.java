
class Solution {
    public int minimumOperations(TreeNode root) {
        if(root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int ans = 0;

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> arr = new ArrayList<>();

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                arr.add(curr.val);

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }

            int n = arr.size();

            List<Integer> sorted = new ArrayList<>(arr);
            Collections.sort(sorted);

            Map<Integer, Integer> map = new HashMap<>();

            for(int i = 0; i < n; i++) {
                map.put(sorted.get(i), i);
            }

            boolean[] vis = new boolean[n];

            for(int i = 0; i < n; i++) {
                if(vis[i] || map.get(arr.get(i)) == i)
                    continue;

                int j = i;
                int cycle = 0;

                while(!vis[j]) {
                    vis[j] = true;
                    j = map.get(arr.get(j));
                    cycle++;
                }

                ans += cycle - 1;
            }
        }

        return ans;
    }
}
