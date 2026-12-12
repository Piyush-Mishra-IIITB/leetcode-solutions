class Solution {
    public int minAddToMakeValid(String s) {
        int open=0;
        int count=0;
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(curr=='('){
                open++;
            }else{
                open--;
            }
            if(open<0){
                count+=Math.abs(open);
                open=0;
            }
        }
        return open+count;
    }
}