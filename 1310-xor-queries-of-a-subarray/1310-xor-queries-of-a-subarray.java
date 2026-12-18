class Solution {
    public int[] xorQueries(int[] arr, int[][] quer) {
        int pr[]=new int[arr.length];
        pr[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            pr[i]=pr[i-1]^arr[i];
        }
        int op[]=new int[quer.length];
        for(int i=0;i<quer.length;i++){
            int a[]=quer[i];
            int f=a[0];
            int s=a[1];
            if(f>0){
                op[i]=pr[f-1]^pr[s];
            }else{
                op[i]=pr[s];
            }
        }
        return op;
    }
}