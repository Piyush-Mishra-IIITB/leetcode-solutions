
class Solution {
    Integer dp[][];
    public int splitArray(int[] nums, int k) {
        dp=new Integer[nums.length][k+1];
        int arr[] = new int[nums.length];
        arr[0] = nums[0];

        for (int i = 1; i < arr.length; i++) {
            arr[i] = nums[i] + arr[i-1];
        }

        return helper(arr, 0, nums.length-1, k-1);
    }

    public int helper(int arr[], int st, int end, int k) {

        if (k == 0) {
            return arr[end] - (st > 0 ? arr[st-1] : 0);
        }
        if(dp[st][k]!=null){
            return dp[st][k];
        }
        int value = Integer.MAX_VALUE;

        for (int i = st; i < end; i++) {

            int val = arr[i] - (st > 0 ? arr[st-1] : 0);

            int h = helper(arr, i+1, end, k-1);

            value = Math.min(value, Math.max(val, h));
        }

        return dp[st][k]=value;
    }
}
