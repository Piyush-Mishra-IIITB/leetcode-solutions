class Solution {
    public class pair{
        int fir;
        int sec;
        public pair(int fir,int sec){
            this.fir=fir;
            this.sec=sec;
        }
    }
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr,(a,b)->{
            if(a[1]!=b[1]){
                return a[1]-b[1];
            }
            return a[0]-b[0];
        });
        Stack<pair>ss=new Stack<>();
        for(int i=0;i<arr.length;i++){
            int a[]=arr[i];
            int u=a[0];
            int v=a[1];
            if(!ss.isEmpty() && ss.peek().sec>u){
                continue;
            }
            ss.push(new pair(u,v));
        }
        return arr.length-ss.size();
    }
}