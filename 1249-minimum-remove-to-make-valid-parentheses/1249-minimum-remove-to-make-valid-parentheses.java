class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Character>ss=new Stack<>();
        int open=0;
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(curr=='('){
                open++;
                ss.push(curr);
            }else if(curr==')'){
                if(open>0){
                    ss.push(curr);
                }
                open--;
                if(open<0){
                    open=0;
                }
            }else{
                ss.push(curr);
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!ss.isEmpty()){
            char curr=ss.pop();
            if(open>0){
                if(curr=='('){
                    open--;
                }else{
                    sb.append(curr);
                }
            }else{
                sb.append(curr);
            }
        }
        return sb.reverse().toString();
    }
}