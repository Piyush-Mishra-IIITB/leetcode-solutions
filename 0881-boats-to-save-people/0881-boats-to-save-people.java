class Solution {
    public int numRescueBoats(int[] arr, int limit) {
        Arrays.sort(arr);
        int op=0;
        int i=0;
        int j=arr.length-1;
        while(i<=j){
            if(arr[i]+arr[j]<=limit){
                i++;
                j--;
                op++;
            }else{
                op++;
                j--;
            }
        }
        return op;
    }
}