class Solution {
    public int maximum69Number (int n) {
           StringBuilder sb=new StringBuilder();
           int val=0;
           while(n>0){
              
             sb.append(n%10);
             n=n/10;
          }
          sb.reverse();
          for(int i=0;i<sb.length();i++){
          
            char curr=sb.charAt(i);
             System.out.println(curr+","+i);
            if(curr=='6'){
                sb.setCharAt(i,'9');
                break;
            }
          }
          int op = 0;
for (int i = 0; i < sb.length(); i++) {
    char curr = sb.charAt(i);
    op = op * 10 + (curr - '0');
}
          return op;
       
    }
}