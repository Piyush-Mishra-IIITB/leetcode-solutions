class Solution {
    public class pair{
        String s;
        int moves;
        public pair(String s,int moves){
            this.s=s;
            this.moves=moves;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<pair>qq=new LinkedList<>();
        qq.add(new pair(beginWord,1));
        HashSet<String>hs=new HashSet<>();
        hs.add(beginWord);
        while(!qq.isEmpty()){
            pair p=qq.poll();
            String curr=p.s;
            int mo=p.moves;
            if(curr.equals(endWord)){
                return mo;
            }
            
            
            for(int i=0;i<wordList.size();i++){
               int count=0;
               String re=wordList.get(i);
               if(hs.contains(re)){
                continue;
               }
               for(int j=0;j<Math.min(curr.length(),re.length());j++){
                   if(re.charAt(j)!=curr.charAt(j)){
                      count++;
                   }
               }
               if(count==1){
                qq.add(new pair(re,mo+1));
                hs.add(re);
               }
            }
        }
        return 0;
    }
}