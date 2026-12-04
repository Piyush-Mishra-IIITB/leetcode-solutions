class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return helper(nums,k)-helper(nums,k-1);
    }
    public int helper(int arr[],int k){
        int noOfodd=0;
        int low=0;
        int op=0;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
              if(curr%2!=0){
                noOfodd++;
              }
              while(noOfodd>k){
                  if(arr[low]%2!=0){
                    noOfodd--;
                  }
                  low++;
              }
             op+=i-low+1;
        }
        return op;
    }
}