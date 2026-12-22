class Solution {
    public boolean helper(boolean arr[]){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==false){
                return true;
            }
        }
        return false;
    }
    public int[] deckRevealedIncreasing(int[] arr) {
        Arrays.sort(arr);
        int op[]=new int[arr.length];
        op[0]=1;
        boolean vis[]=new boolean[arr.length];
        vis[0]=true;
        int val=2;
        int count=0;
        while(helper(vis)){
            for(int i=0;i<arr.length;i++){
                if(vis[i]==false){
                    count++;
                }
                if(count==2){
                   op[i]=val;
                   vis[i]=true;
                   val++;
                   count=0;
                }
            }
        }
        int ans[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            ans[i]=arr[op[i]-1];
        }
        return ans;
    }
}