/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<Integer> preorder(Node root) {
       List<Integer>ll=new ArrayList<>();
        helper(root,ll);
        return ll;
    }
    public void helper(Node root,List<Integer>ll){
        if(root==null){
            return;
        }
        List<Node>ch=root.children;
        ll.add(root.val);
        for(int i=0;i<ch.size();i++){
            helper(ch.get(i),ll);
        } 
    }
}