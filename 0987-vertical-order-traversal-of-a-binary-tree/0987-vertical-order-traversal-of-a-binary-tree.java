/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public class pair {
        TreeNode curr;
        int row;
        int col;

        public pair(TreeNode curr, int row, int col) {
            this.curr = curr;
            this.row = row;
            this.col = col;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> hm = new TreeMap<>();

        Queue<pair> qq = new LinkedList<>();
        qq.add(new pair(root, 0, 0));

        while (!qq.isEmpty()) {

            pair p = qq.poll();

            TreeNode c = p.curr;
            int r = p.row;
            int co = p.col;

            hm.putIfAbsent(co, new TreeMap<>());
            hm.get(co).putIfAbsent(r, new PriorityQueue<>());

            hm.get(co).get(r).add(c.val);

            if (c.left != null) {
                qq.add(new pair(c.left, r + 1, co - 1));
            }

            if (c.right != null) {
                qq.add(new pair(c.right, r + 1, co + 1));
            }
        }

        List<List<Integer>> op = new ArrayList<>();

        for (int col : hm.keySet()) {
            List<Integer> lp = new ArrayList<>();

            for (int row : hm.get(col).keySet()) {
                while (!hm.get(col).get(row).isEmpty()) {
                    lp.add(hm.get(col).get(row).poll());
                }
            }

            op.add(lp);
        }

        return op;
    }
}