class Solution {
    public class pair{
        int ind;
        int val;
        public pair(int ind,int val){
            this.ind=ind;
            this.val=val;
        }
    }
    public int[] shortestToChar(String s, char c) {
        List<Integer>ll=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                ll.add(i);
            }
        }
        int op[]=new int[s.length()];
        boolean vis[]=new boolean[s.length()];
        Queue<pair>qq=new LinkedList<>();
        for(int i=0;i<ll.size();i++){
            qq.add(new pair(ll.get(i),0));
            op[ll.get(i)]=0;
            vis[ll.get(i)]=true;
        }
        while(!qq.isEmpty()){
            pair curr=qq.poll();
            int in=curr.ind;
            int vo=curr.val;
            
            if(in<s.length()-1){
                if(vis[in+1]==false){
                    qq.add(new pair(in+1,vo+1));
                    op[in+1]=vo+1;
                    vis[in+1]=true;
                }
            }
            if(in>0){
                if(vis[in-1]==false){
                    qq.add(new pair(in-1,vo+1));
                    op[in-1]=vo+1;
                    vis[in-1]=true;
                }
            }
        }
        return op;
    }
}