class Solution {
    public int maxFrequency(int[] arr, int k) {
        Arrays.sort(arr);

        int n = arr.length;
        long prefix[] = new long[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int start = 0;
        int ans = 1;

        for (int i = 0; i < n; i++) {

            int length = i - start + 1;
            long sum = prefix[i] - (start > 0 ? prefix[start - 1] : 0);

            long cost = (long) arr[i] * length - sum;

            while (cost > k) {
                start++;
                length = i - start + 1;
                sum = prefix[i] - (start > 0 ? prefix[start - 1] : 0);
                cost = (long) arr[i] * length - sum;
            }

            ans = Math.max(ans, length);
        }

        return ans;
    }
}