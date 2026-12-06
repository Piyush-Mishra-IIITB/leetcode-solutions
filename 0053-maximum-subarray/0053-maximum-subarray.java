class Solution {
    public int maxSubArray(int[] arr) {
        int max=arr[0];
        int var=arr[0];
        for(int i=1;i<arr.length;i++){
             int v=arr[i];
             int v2=var+v;
             var=Math.max(v,v2);
             max=Math.max(max,var);
        }
        return max;
    }
}