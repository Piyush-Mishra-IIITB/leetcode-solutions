
class Solution {
    public long maximumSumOfHeights(int[] arr) {
        long op = 0;

        for (int i = 0; i < arr.length; i++) {
            long value = arr[i];
            int prev = arr[i];
            for (int j = i - 1; j >= 0; j--) {
                prev = Math.min(prev, arr[j]);
                value += prev;
            }
            prev = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                prev = Math.min(prev, arr[j]);
                value += prev;
            }

            op = Math.max(op, value);
        }

        return op;
    }
}
