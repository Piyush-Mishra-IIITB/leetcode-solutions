class Solution {
    public List<String> letterCasePermutation(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            sb.append(s.charAt(i));
        }
        HashSet<String>hs=new HashSet<>();
        hs.add(s);
        helper(sb,hs);
        List<String>op=new ArrayList<>();
        for(String it:hs){
               op.add(it);
        }
        return op;
    }
    public void helper(StringBuilder sb,HashSet<String>hs){
        for(int i=0;i<sb.length();i++){
            char curr=sb.charAt(i);
            if(Character.isLetter(curr)){
                sb.setCharAt(i,Character.toUpperCase(curr));
                if(hs.contains(sb.toString())==false){
                    hs.add(sb.toString());
                    helper(sb,hs);
                    hs.remove(sb);
                    sb.setCharAt(i,curr);
                }
                sb.setCharAt(i,Character.toLowerCase(curr));
                if(hs.contains(sb.toString())==false){
                    hs.add(sb.toString());
                    helper(sb,hs);
                    hs.remove(sb);
                    sb.setCharAt(i,curr);
                }
            }
        }
    }
}