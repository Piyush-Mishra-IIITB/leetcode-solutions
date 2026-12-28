class Solution {
    public int[][] floodFill(int[][] arr, int sr, int sc, int color) {
        if(arr[sr][sc]==color){
            return arr;
        }
        helper(arr,sr,sc,color,arr[sr][sc]);
        return arr;
    }
    public void helper(int arr[][],int sr,int sc,int col,int org){
         if(sr<0 || sr>arr.length-1 || sc<0 || sc>arr[0].length-1 || arr[sr][sc]!=org){
            return;
         }
         arr[sr][sc]=col;
         helper(arr,sr+1,sc,col,org);
         helper(arr,sr-1,sc,col,org);
         helper(arr,sr,sc+1,col,org);
         helper(arr,sr,sc-1,col,org);
    }
}