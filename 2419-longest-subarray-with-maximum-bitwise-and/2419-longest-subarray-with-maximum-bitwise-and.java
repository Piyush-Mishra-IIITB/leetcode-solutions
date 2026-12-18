class Solution {
    public int longestSubarray(int[] arr) {
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            max=Math.max(arr[i],max);
        }
        int i=0;
        int op=0;
        while(i<arr.length){
            while(i<arr.length && arr[i]!=max){
                i++;
            }
            int j=i;
            while(j<arr.length && arr[j]==max){
                j++;
            }
            op=Math.max(j-i,op);
            i=j+1;
        }
        return op;
    }
}