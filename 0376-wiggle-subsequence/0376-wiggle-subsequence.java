class Solution {
    Integer dp[][][];
    public int wiggleMaxLength(int[] nums) {
        dp=new Integer[nums.length+1][nums.length+2][4];
        return helper(nums,0,-1,1);
    }
    public int helper(int arr[],int ind,int prev,int pos){
       if(ind==arr.length){
        return 0;
       }
       if(dp[ind][prev+1][pos+1]!=null){
        return dp[ind][prev+1][pos+1];
       }
        int op=Integer.MIN_VALUE;
        int a=helper(arr,ind+1,prev,pos);
        op=Math.max(a,op);
        if(prev==-1 || ((arr[ind]>arr[prev])&& pos==1)){
            int b=1+helper(arr,ind+1,ind,-1);
            op=Math.max(b,op);
        }
        if(prev==-1 || ((arr[ind]<arr[prev])&& pos==-1)){
            int b=1+helper(arr,ind+1,ind,1);
            op=Math.max(b,op);
        }

        return dp[ind][prev+1][pos+1]=op;
    }
}