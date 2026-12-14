class Solution {
    public int minimizedMaximum(int n, int[] arr) {
        int st=1;
        int end=arr[0];
        for(int i=0;i<arr.length;i++){
            end=Math.max(end,arr[i]);
        }
        while(st<=end){
            int mid=st+(end-st)/2;
            if(helper(arr,mid,n)){
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return st;
    }
    public boolean helper(int arr[],int max,int n){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%max==0){
                count+=arr[i]/max;
            }else{
                count+=arr[i]/max+1;
            }
        }
        return count<=n;
    }
}