class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int op[][]=new int[m][n];
         for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                op[i][j]=matrix[i][j];
            }
         }
         for(int i=0;i<n;i++){
            int max=Integer.MIN_VALUE;
            for(int j=0;j<m;j++){
               max=Math.max(max,op[j][i]);
               System.out.print("i"+ i);
               System.out.print("j"+ j);
            }
            System.out.println();
            for(int j=0;j<m;j++){
               if(op[j][i]==-1){
                op[j][i]=max;
               }
            }
         }
         return op;
    }
}