class Solution {
    public boolean canMakeSubsequence(String str1, String str2) {
        int ind=0;
        for(int i=0;i<str2.length();i++){
            char curr=str2.charAt(i);
            while(ind<str1.length()){
                if(str1.charAt(ind)==curr){
                    break;
                }else if(curr!='a' && curr-1==str1.charAt(ind)){
                    break;
                }else if(curr=='a'&& str1.charAt(ind)=='z'){
                    break;
                }else{
                    ind++;
                }
            }
            
            if(ind==str1.length() && i<=str2.length()-1){
                return false;
            }
            System.out.println(ind);
            ind++;
            
        }
        return true;
    }
}