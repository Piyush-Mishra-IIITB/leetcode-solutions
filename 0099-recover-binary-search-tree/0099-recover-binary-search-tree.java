
class Solution {
    public void recoverTree(TreeNode root) {
        List<Integer> ll = new ArrayList<>();
        inorder(root, ll);

        List<Integer> l = new ArrayList<>(ll);
        Collections.sort(l);

        int first = -1;
        int second = -1;

        for(int i = 0; i < ll.size(); i++) {
            if(!ll.get(i).equals(l.get(i))) {
                if(first == -1) {
                    first = ll.get(i);
                    second = l.get(i);
                } else {
                    second = ll.get(i);
                }
            }
        }

        swap(root, first, second);
    }

    public void swap(TreeNode root, int first, int second) {
        if(root == null) return;

        if(root.val == first) {
            root.val = second;
        }
        else if(root.val == second) {
            root.val = first;
        }

        swap(root.left, first, second);
        swap(root.right, first, second);
    }

    public void inorder(TreeNode root, List<Integer> ll) {
        if(root == null) return;

        inorder(root.left, ll);
        ll.add(root.val);
        inorder(root.right, ll);
    }
}
