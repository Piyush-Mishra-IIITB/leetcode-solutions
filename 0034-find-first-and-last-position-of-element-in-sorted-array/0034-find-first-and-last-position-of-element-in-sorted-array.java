class Solution {
    public int[] searchRange(int[] arr, int target) {
        int st=0;
        if(arr.length == 0){
           return new int[]{-1, -1};
        }
        int end=arr.length-1;
        int op[]=new int[2];
        op[0]=-1;
        op[1]=-1;
        int ends=-1;
        int sts=-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(arr[mid]==target){
                st=mid+1;
                ends=mid;
            }else if(arr[mid]>target){
                end=mid-1;
            }
            else {
                st=mid+1;
            }
        }
        st=0;
        end=arr.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(arr[mid]==target){
                sts=mid;
                end=mid-1;
            }else if(arr[mid]>target){
                end=mid-1;
            }
            else{
                st=mid+1;
            }
        }
        op[0]=sts;
        op[1]=ends;
        return op;
    }
}