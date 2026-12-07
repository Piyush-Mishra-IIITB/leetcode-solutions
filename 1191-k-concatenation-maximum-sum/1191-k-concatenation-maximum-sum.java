class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        long mod = 1000000007;
        long total = 0;

        for (int val : arr) {
            total += val;
        }

        long max = 0;
        long curr = 0;

        int len = (k == 1) ? arr.length : 2 * arr.length;

        for (int i = 0; i < len; i++) {
            long val = arr[i % arr.length];

            curr = Math.max(0, curr + val);
            max = Math.max(max, curr);
        }

        long ans = max;

        if (k > 2 && total > 0) {
            ans += (k - 2L) * total;
        }

        return (int)(ans % mod);
    }
}