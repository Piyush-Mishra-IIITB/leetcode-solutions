class Solution {
    public List<Long> minOperations(int[] nums, int[] queries) {
        Arrays.sort(nums);

        long sum[] = new long[nums.length];

        sum[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            sum[i] = sum[i - 1] + nums[i];
        }

        List<Long> ll = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < queries.length; i++) {
            int curr = queries[i];

            int vl = helper(nums, curr);

            long left = (long) vl * curr;
            if (vl > 0) {
                left -= sum[vl - 1];
            }

            long right = sum[n - 1] - (vl > 0 ? sum[vl - 1] : 0);
            right -= (long) (n - vl) * curr;

            ll.add(left + right);
        }

        return ll;
    }

    public int helper(int arr[], int targ) {
        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] == targ) {
                end = mid - 1;
            } else if (arr[mid] > targ) {
                end = mid - 1;
            } else if (arr[mid] < targ) {
                st = mid + 1;
            }
        }

        return st;
    }
}