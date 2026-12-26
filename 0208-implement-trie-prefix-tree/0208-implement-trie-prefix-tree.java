public class Node{
    Node  arr[]=new Node[26];
    boolean flag=false;
    Node next(char curr){
        return arr[curr-'a'];
    }
    Boolean contains(char curr){
        return arr[curr-'a']!=null;
    }
    void put(char curr){
        arr[curr-'a']=new Node();
    }
}

class Trie {
    Node root;
    public Trie() {
        root=new Node();
    }
    
    public void insert(String word) {
        Node temp=root;
        for(int i=0;i<word.length();i++){
            char curr=word.charAt(i);
            if(temp.contains(curr)){
                temp=temp.next(curr);
            }else{
                temp.put(curr);
                temp=temp.next(curr);
            }
        }
        temp.flag=true;
    }
    
    public boolean search(String word) {
        Node temp=root;
        for(int i=0;i<word.length();i++){
             char curr=word.charAt(i);
             if(temp.contains(curr)==false){
                return false;
             }else{
                temp=temp.next(curr);
             }
        }
        return temp.flag;
    }
    
    public boolean startsWith(String word) {
        Node temp=root;
        for(int i=0;i<word.length();i++){
             char curr=word.charAt(i);
             if(temp.contains(curr)==false){
                return false;
             }else{
                temp=temp.next(curr);
             }
        }
        return temp!=null;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */