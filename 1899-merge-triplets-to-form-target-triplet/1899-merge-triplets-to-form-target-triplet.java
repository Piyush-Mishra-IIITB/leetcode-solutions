class Solution {
    public boolean mergeTriplets(int[][] arr, int[] target) {
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        int a=-1;
        int b=-1;
        int c=-1;
        for(int i=0;i<arr.length;i++){
             int curr[]=arr[i];
             int x=curr[0];
             int y=curr[1];
             int z=curr[2];
             if(target[0]>=x && target[1]>=y && target[2]>=z){
                a=Math.max(a,x);
                b=Math.max(b,y);
                c=Math.max(c,z);
             }
        }
        if(target[0]==a && target[1]==b && target[2]==c){
            
            return true;
        }
        return false;
    }
}