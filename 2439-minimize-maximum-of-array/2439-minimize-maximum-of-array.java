class Solution {
    public int minimizeArrayValue(int[] nums) {
        int st = 0;
        int end = 0;

        for (int x : nums) {
            end = Math.max(end, x);
        }

        int ans = end;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (helper(nums, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return ans;
    }

    public boolean helper(int arr[], int val) {
        long extra = 0;

        for (int i = arr.length - 1; i > 0; i--) {
            extra = Math.max(0, extra + arr[i] - val);
        }

        return arr[0] + extra <= val;
    }
}