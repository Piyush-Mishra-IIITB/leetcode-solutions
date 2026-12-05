class Solution {
    public String resultingString(String s) {
        Stack<Character>ss=new Stack<>();
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(ss.isEmpty()==false){
                if((ss.peek()-'a'+1)%26==curr-'a' || (curr-'a'+1)%26==ss.peek()-'a'){
                    ss.pop();
                    continue;
                }
            }
            ss.push(curr);
        }
        StringBuilder sb=new StringBuilder();
       while(!ss.isEmpty()){
          sb.append(ss.pop());
       }
       return sb.reverse().toString();
    }
}