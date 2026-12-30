class Solution {

    public class pair {
        int val;
        int ind;
        int i;
        int j;

        public pair(int val,int ind,int i,int j) {
            this.val=val;
            this.ind=ind;
            this.i=i;
            this.j=j;
        }
    }

    Queue<pair> qq = new LinkedList<>();

    public int shortestBridge(int[][] arr) {

        int n=arr.length;
        int m=arr[0].length;

        boolean found=false;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==1){
                    change(arr,i,j);
                    found=true;
                    break;
                }
            }
            if(found) break;
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==2){
                    qq.add(new pair(0,0,i,j));
                }
            }
        }

        int dr[]={1,-1,0,0};
        int dc[]={0,0,1,-1};

        while(!qq.isEmpty()){

            pair p=qq.poll();

            int r=p.i;
            int c=p.j;
            int in=p.ind;

            for(int d=0;d<4;d++){

                int nr=r+dr[d];
                int nc=c+dc[d];

                if(nr<0 || nr>=n || nc<0 || nc>=m)
                    continue;

                if(arr[nr][nc]==1){
                    return in;
                }

                if(arr[nr][nc]==0){
                    arr[nr][nc]=2;
                    qq.add(new pair(0,in+1,nr,nc));
                }
            }
        }

        return -1;
    }

    public void change(int arr[][],int i,int j){

        if(i<0 || i>=arr.length ||
           j<0 || j>=arr[0].length ||
           arr[i][j]!=1){
            return;
        }

        arr[i][j]=2;

        change(arr,i+1,j);
        change(arr,i-1,j);
        change(arr,i,j+1);
        change(arr,i,j-1);
    }
}