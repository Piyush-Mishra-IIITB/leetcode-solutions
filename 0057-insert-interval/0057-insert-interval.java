class Solution {
    public class pair{
        int a;
        int b;
        public pair(int a,int b){
            this.a=a;
            this.b=b;
        }
    }
    public int[][] insert(int[][] interval, int[] newInterval) {
        int arr[][]=new int[interval.length+1][2];
        for(int i=0;i<interval.length;i++){
            int curr[]=interval[i];
            int a=curr[0];
            int b=curr[1];
            arr[i][0]=a;
            arr[i][1]=b;
        }
        
        arr[interval.length][0]=newInterval[0];
        arr[interval.length][1]=newInterval[1];
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        Stack<pair>ss=new Stack<>();
        for(int i=0;i<arr.length;i++){
            int curr[]=arr[i];
            int a=curr[0];
            int b=curr[1];
            if(!ss.isEmpty()){
                pair p=ss.peek();
                int a1=p.a;
                int a2=p.b;
                if(a2>=a){
                    int end=Math.max(b,a2);
                    ss.pop();
                    ss.push(new pair(a1,end));
                }else{
                    ss.push(new pair(a,b));
                }
            }else{
                ss.push(new pair(a,b));
            }
        }
        int op[][]=new int[ss.size()][2];
        int length=ss.size()-1;
        while(!ss.isEmpty()){
            pair p=ss.pop();
            op[length][0]=p.a;
            op[length][1]=p.b;
            length--;
        }
        return op;
    }
}