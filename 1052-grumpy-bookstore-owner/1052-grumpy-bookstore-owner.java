class Solution {
    public int maxSatisfied(int[] arr, int[] nums, int min) {
        int init=0;
        for(int i=0;i<arr.length;i++){
             if(nums[i]==0){
                init+=arr[i];
             }
        }
        int start=0;
        int end=min-1;
        int no=0;
        for(int i=0;i<=end;i++){
            if(nums[i]==1){
                no+=arr[i];
            }
        }
        int op=no;
        while(end<arr.length-1){
              
              int val1=nums[start];
              int val2=arr[start];
              if(val1==1){
                no-=val2;
              }
              start++;
              end++;
              int val3=nums[end];
              int val4=arr[end];
              if(val3==1){
                no+=val4;
              }
              op=Math.max(op,no);
        }
        return init+op;
    }
}