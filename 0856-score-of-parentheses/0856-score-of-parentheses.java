class Solution {
    public int scoreOfParentheses(String s) {
        int score=0;
        Stack<Character>ss=new Stack<>();
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(curr!=')'){
                 ss.push(curr);
            }else{
                int value=0;
                while(ss.peek()!='('){
                    value+=ss.pop()-'0';
                }
                ss.pop();
                if(value==0){
                    value=1;
                    char n=(char)(value+'0');
                    ss.push(n);
                }else{
                    int newValue=2*value;
                    char n=(char)(newValue+'0');
                    ss.push(n);
                }
                
            }
        }
        while(!ss.isEmpty()){
              int p=ss.pop()-'0';
              score+=p;
        }
        return score;
    }
}