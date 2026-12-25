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
    public int maxDepth(Node root) {
        return helper(root);
    }
    public int helper(Node root){
        if(root==null){
            return 0;
        }
        List<Node>ch=root.children;
        int curr=0;
        for(int i=0;i<ch.size();i++){
           curr=Math.max(curr,helper(ch.get(i)));
        } 
        return curr+1;
    }
}