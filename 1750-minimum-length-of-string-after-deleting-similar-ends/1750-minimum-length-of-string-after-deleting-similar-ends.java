class Solution {
    public int minimumLength(String s) {
        int i=0;
        int j=s.length()-1;
        while(j>i){
            char a=s.charAt(i);
            char b=s.charAt(j);
            if(a!=b){
                return j-i+1;
            }else{
                 while(i<s.length()-1 && s.charAt(i)==a){
                  i++;
                 }
                  while(j>0 && s.charAt(j)==b){
                  j--;
                 }
            }
            
        }
        if(j==i){
            return 1;
        }
        if(j<i){
           return 0;
        }
        return j-i+1;
    }
}