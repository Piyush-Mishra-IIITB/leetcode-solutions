class Solution {
    public int maxSubarraySumCircular(int[] arr) {
        int max=arr[0];
        int var=arr[0];
        int min=arr[0];
        int var2=min;
        int total=arr[0];
        for(int i=1;i<arr.length;i++){
            total+=arr[i];
             int v=arr[i];
             int v2=v+var;
             int v3=v+var2;
             var=Math.max(v2,v);
             var2=Math.min(v,v3);
             max=Math.max(var,max);
             min=Math.min(min,var2);
        }
        if(max<0){
            return max;
        }
        return Math.max(max,total-min);
    }
}