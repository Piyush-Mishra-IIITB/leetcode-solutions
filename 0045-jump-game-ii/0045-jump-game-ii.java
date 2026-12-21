class Solution {
    Integer dp[];
    public int jump(int[] nums) {
        dp=new Integer[nums.length];
        return helper(nums,0);
    }
    public int helper(int arr[],int ind){
        if(ind>=arr.length-1){
            return 0;
        }
        if(dp[ind]!=null){
            return dp[ind];
        }
        int curr=arr[ind];
        if(curr==0){
            return Integer.MAX_VALUE;
        }
        int steps=Integer.MAX_VALUE;
        for(int i=1;i<=curr;i++){
            int help=helper(arr,ind+i);
            if(help!=Integer.MAX_VALUE){
                steps=Math.min(steps,1+help);
            }
        }
        return dp[ind]=steps;
    }
}