class Solution {
    public int partitionString(String s) {
        HashMap<Character,Integer>hm=new HashMap<>();
        int op=0;
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(hm.containsKey(curr)){
              System.out.println(i);
              op++;
              hm.clear();
               hm.put(curr,1);
            }else{
                hm.put(curr,1);
            }
        }
        return op+1;
    }
}