class Solution {
    public long maxProduct(int[] arr) {
        int narr[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
             narr[i]=Math.abs(arr[i]);
        }
        Arrays.sort(narr);
        return 100000*(long)narr[arr.length-1]*(long)narr[arr.length-2];
    }
}