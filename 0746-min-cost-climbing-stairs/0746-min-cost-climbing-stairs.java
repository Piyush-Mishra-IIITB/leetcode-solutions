class Solution {
    Integer dp[];
    public int minCostClimbingStairs(int[] cost) {
        dp=new Integer[cost.length+1];
        return Math.min(helper(cost,0),helper(cost,1));
    }
    public int helper(int cost[],int ind){
        if(ind>=cost.length){
            return 0;
        }
        if(dp[ind]!=null){
            return dp[ind];
        }
        int curr=cost[ind];
        int a=helper(cost,ind+1);
        int b=helper(cost,ind+2);
        return dp[ind]=curr+Math.min(a,b);
    }
}