class Solution {
    public String reverseParentheses(String s) {
        StringBuilder sb=new StringBuilder();
        Stack<Character>ss=new Stack<>();
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(curr!=')'){
                ss.push(curr);
            }else{
                StringBuilder sb1=new StringBuilder();
                while(ss.peek()!='('){
                      sb1.append(ss.pop());
                }
                ss.pop();
                for(int j=0;j<sb1.length();j++){
                   ss.push(sb1.charAt(j));
                }
            }
        }
        while(!ss.isEmpty()){
            sb.append(ss.pop());
        }
        return sb.reverse().toString();
    }
}