class Solution {
    int count = 0;

    public int pathSum(TreeNode root, int targ) {
        if (root == null) {
            return 0;
        }

        helper(root, targ, 0L);
        pathSum(root.left, targ);
        pathSum(root.right, targ);

        return count;
    }

    public void helper(TreeNode root, int targ, long sum) {
        if (root == null) {
            return;
        }

        sum += root.val;

        if (sum == targ) {
            count++;
        }

        helper(root.left, targ, sum);
        helper(root.right, targ, sum);
    }
}