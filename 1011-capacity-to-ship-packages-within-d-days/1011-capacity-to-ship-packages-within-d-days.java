class Solution {
    public int shipWithinDays(int[] arr, int days) {
        int total=0;
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            total+=arr[i];
            min=Math.max(arr[i],min);
        }
        int st=min;
        int end=total;
        int op=total;
        while(st<end){
            int mid=st+(end-st)/2;
            int value=helper(arr,mid);
            if(value<=days){
                op=Math.min(op,mid);
                end=mid;
            }else if(value>days){
                 st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return op;
    }
    public int helper(int arr[],int val){
        int days=1;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum>val){
                days++;
                sum=arr[i];
            }
        }
        return days;
    }
}