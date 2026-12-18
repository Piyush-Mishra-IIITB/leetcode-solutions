class Solution {
    public int minOperations(int[] arr, int k) {
        int or=arr[0];
        for(int i=1;i<arr.length;i++){
            or=or^arr[i];
        }
        int ans=count(or^k);
        return ans;
    }
    public int count(int n){
        int c=0;
        for(int i=0;i<=31;i++){
            if((n & 1<<i)!=0){
               c++;
            }
        }
        return c;
    }
}