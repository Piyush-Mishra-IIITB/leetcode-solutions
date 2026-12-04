class Solution {
    public long minimumRemoval(int[] arr) {
        Arrays.sort(arr);

        int n = arr.length;
        long total = 0;

        for (int x : arr) {
            total += x;
        }

        long prefix = 0;
        long ans = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            long cost = prefix + total - prefix
                      - (long) arr[i] * (n - i);

            ans = Math.min(ans, cost);
            prefix += arr[i];
        }

        return ans;
    }
}