class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int ans[] = new int[n];
        Arrays.fill(ans, -1);

        if (2 * k + 1 > n) return ans;

        long sum = 0;
        int window = 2 * k + 1;

        for (int i = 0; i < window; i++) {
            sum += nums[i];
        }

        ans[k] = (int)(sum / window);

        for (int i = window; i < n; i++) {
            sum += nums[i] - nums[i - window];
            ans[i - k] = (int)(sum / window);
        }

        return ans;
    }
}