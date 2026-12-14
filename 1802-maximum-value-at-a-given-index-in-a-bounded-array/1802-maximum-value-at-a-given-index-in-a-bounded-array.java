class Solution {
    public int maxValue(int n, int index, int maxSum) {
        int st = 1;
        int end = maxSum;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (helper(n, index, mid, maxSum)) {
                st = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return end;
    }

    public boolean helper(int n, int ind, int max, int given) {

        long value = max;

        // Right side
        int count = n - ind - 1;
        int dec = Math.min(count, max - 1);

        value += (long) dec * (2L * max - dec - 1) / 2;
        value += count - dec;

        // Left side
        count = ind;
        dec = Math.min(count, max - 1);

        value += (long) dec * (2L * max - dec - 1) / 2;
        value += count - dec;

        return value <= given;
    }
}