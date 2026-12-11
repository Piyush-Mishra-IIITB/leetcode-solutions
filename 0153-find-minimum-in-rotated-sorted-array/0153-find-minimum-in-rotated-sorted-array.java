class Solution {
    public int findMin(int[] arr) {
        int st=0;
        int end=arr.length-1;
        int min=arr[0];
        while(st<end){
            int mid=st+(end-st)/2;
            if(arr[mid]<arr[end]){
                min=Math.min(min,arr[mid]);
                end=mid;
            }else{
                st=mid+1;
            }
        }
        return Math.min(arr[st],min);
    }
}