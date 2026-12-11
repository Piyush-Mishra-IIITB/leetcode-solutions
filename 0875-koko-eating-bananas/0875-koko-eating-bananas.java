class Solution {
    public int minEatingSpeed(int[] arr, int h) {
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            max = Math.max(arr[i], max);
        }

        int st = 1;
        int end = max;

        while (st < end) {
            int mid = st + (end - st) / 2;
            long value = helper(arr, mid);

            if (value <= h) {
                end = mid;
            } else {
                st = mid + 1;
            }
        }

        return st;
    }

    public long helper(int arr[], int var) {
        long r = 0;

        for (int i = 0; i < arr.length; i++) {
            r += (arr[i] + (long)var - 1) / var;
        }

        return r;
    }
}