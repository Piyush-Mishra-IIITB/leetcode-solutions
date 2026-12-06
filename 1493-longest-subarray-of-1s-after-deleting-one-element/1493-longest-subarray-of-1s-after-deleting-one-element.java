class Solution {
    public int longestSubarray(int[] arr) {
        int arrr[]=new int[2];
        int start=0;
        int op=0;
        for(int i=0;i<arr.length;i++){
            arrr[arr[i]]++;
            while(arrr[0]>1){
                arrr[arr[start]]--;
                start++;
            }
            op=Math.max(op,i-start+1);
        }
        return op-1;
    }
}