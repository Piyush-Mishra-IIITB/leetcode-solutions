class Solution {
    public int findMin(int[] arr) {
        int st=0;
        int end=arr.length-1;
        int op=arr[0];
        while(st<=end){
            int mid=st+(end-st)/2;
            if(arr[mid]<arr[end]){
                op=Math.min(op,arr[mid]);
                end=mid-1;
            }else{
                op=Math.min(op,arr[st]);
                st=mid+1;
            }
        }
        return op;
    }
}