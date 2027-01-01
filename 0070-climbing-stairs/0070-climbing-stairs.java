class Solution {
    Integer dp[];
    public int climbStairs(int n) {
        dp=new Integer[n+1];
        return helper(n,0);
    }
    public int helper(int n,int curr){
        if(n==curr){
            return 1;
        }
        if(curr>n){
            return 0;
        }
        if(dp[curr]!=null){
            return dp[curr];
        }
        int total=helper(n,curr+1) + helper(n,curr+2);
        return dp[curr]=total;
    }
}