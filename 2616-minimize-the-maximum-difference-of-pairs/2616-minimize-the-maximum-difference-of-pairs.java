class Solution {
    public int minimizeMax(int[] arr, int p) {
        if (p == 0) return 0;

        Arrays.sort(arr);

        int st = 0;
        int end = arr[arr.length - 1] - arr[0];

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (helper(arr, p, mid)) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return st;
    }

    public boolean helper(int arr[], int p, int max) {
        int count = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] <= max) {
                count++;
                i++;
            }
        }

        return count >= p;
    }
}