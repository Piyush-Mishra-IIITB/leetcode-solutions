class Solution {
    public int maximumTastiness(int[] arr, int k) {
          Arrays.sort(arr);
          int min=0;
          int max=arr[arr.length-1]-arr[0];
          while(max>=min){
            int mid=min+(max-min)/2;
            if(helper(arr,k,mid)){
                min=mid+1;
            }else{
                max=mid-1;
            }
          }
          return max;
    }
    public boolean helper(int arr[],int k,int value){
        int a=arr[0];
        int count=1;
        for(int i=1;i<arr.length;i++){
            int curr=arr[i];
            int v=curr-a;
            if(v>=value){
                a=curr;
                count++;
            }
        }
        return count>=k;
    }
}