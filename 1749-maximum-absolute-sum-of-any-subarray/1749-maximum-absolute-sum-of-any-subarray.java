class Solution {
    public int maxAbsoluteSum(int[] arr) {
        int min=arr[0];
        int max=arr[0];
        int var1=arr[0];
        int var2=arr[0];
        int op=Math.abs(arr[0]);
        for(int i=1;i<arr.length;i++){
            int v=arr[i];
            int v1=v+var1;
            int v2=v+var2;
            var1=Math.max(v1,v);
            var2=Math.min(v2,v);
            min=Math.min(min,var2);
            max=Math.max(max,var1);
            op=Math.max(op,Math.max(Math.abs(max),Math.abs(min)));
        }
        return op;
    }
}