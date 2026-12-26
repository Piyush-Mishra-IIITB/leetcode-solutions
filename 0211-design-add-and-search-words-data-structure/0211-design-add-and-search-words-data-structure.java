public class Node{
    Node arr[]=new Node[26];
    Boolean flag=false;
    Boolean contains(char curr){
        return arr[curr-'a']!=null;
    }
    Node get(char curr){
        return arr[curr-'a'];
    }
    void put(char curr){
        arr[curr-'a']=new Node();
    }
}
class WordDictionary {
    Node root;
    public WordDictionary() {
        root=new Node();
    }
    
    public void addWord(String word) {
        Node temp=root;
        for(int i=0;i<word.length();i++){
            char curr=word.charAt(i);
            if(temp.contains(curr)){
                temp=temp.get(curr);
            }else{
                temp.put(curr);
                temp=temp.get(curr);
            }
        }
        temp.flag=true;
    }
    
    public boolean search(String word) {
        Node temp=root;
        return helper(word,temp,0);
    }
    public boolean helper(String s,Node temp,int ind){
        if(ind==s.length()){
            return temp.flag;
        }
        char curr=s.charAt(ind);
        boolean ans=false;
        if(curr=='.'){
            for(int i=0;i<26;i++){
                char c=(char)('a'+i);
                if(temp.contains(c)){
                    Node next=temp.get(c);
                    boolean val=helper(s,next,ind+1);
                    ans=ans || val;
                }
            }
            return ans;

        }else{
            if(temp.contains(curr)){
                Node next=temp.get(curr);
                return helper(s,next,ind+1);
            }else{
                return false;
            }
        }
    }

}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */