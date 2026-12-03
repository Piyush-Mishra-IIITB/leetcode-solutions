class Solution {
    public void rotate(int[] arr, int k) {
        k=k%arr.length;
        r(arr,0,arr.length-1);
        r(arr,0,k-1);
        r(arr,k,arr.length-1);
    }
    public void r(int arr[],int start,int end){
        while(start<=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}