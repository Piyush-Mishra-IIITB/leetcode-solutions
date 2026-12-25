
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode vl = find(root, key);

        if(vl == null) {
            return root;
        }
        else if(vl.left != null) {
    int torepl = higher(vl.left);
    root = delete(torepl, root);
    vl.val = torepl;
    return root;
}
else if(vl.right != null) {
    int torepl = smaller(vl.right);
    root = delete(torepl, root);
    vl.val = torepl;
    return root;
}
        else {
            root = delete(key, root);
            return root;
        }
    }

    public TreeNode find(TreeNode root, int key) {
        if(root == null) return null;

        if(root.val == key) return root;
        else if(root.val > key) return find(root.left, key);
        else return find(root.right, key);
    }

    public int smaller(TreeNode root) {
        if(root.left == null) return root.val;
        return smaller(root.left);
    }

    public int higher(TreeNode root) {
        if(root.right == null) return root.val;
        return higher(root.right);
    }

    public TreeNode delete(int key, TreeNode root) {
        if(root == null) return null;

        if(root.val > key) {
            root.left = delete(key, root.left);
        }
        else if(root.val < key) {
            root.right = delete(key, root.right);
        }
        else {
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;
        }

        return root;
    }
}
