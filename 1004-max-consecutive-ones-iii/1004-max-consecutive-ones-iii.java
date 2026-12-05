class Solution {
    public int longestOnes(int[] arr, int k) {
        int low=0;
        int nums[]=new int[2];
        int op=0;
        for(int i=0;i<arr.length;i++){
             int curr=arr[i];
             nums[curr]++;
             
             while(nums[1]+k<i-low+1){
                      nums[arr[low]]--;
                      low++;            
             }
             if(nums[1]+k>=i-low+1){
                op=Math.max(op,i-low+1);
             }
        }
        return op;
    }
}