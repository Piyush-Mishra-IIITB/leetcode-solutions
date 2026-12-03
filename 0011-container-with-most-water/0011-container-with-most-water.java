class Solution {
    public int maxArea(int[] arr) {
        int i=0;
        int j=arr.length-1;
        int op=0;
        while(j>=i){
            if(arr[i]>=arr[j]){
               op=Math.max(op,arr[j]*(j-i));
               j--;
            }else{
                op=Math.max(op,arr[i]*(j-i));
                i++;
            }
        }
        return op;

    }
}