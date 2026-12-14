class Solution {
    public int minimumSize(int[] arr, int max) {
        int st = 1;
        int end = arr[0];

        for (int i = 0; i < arr.length; i++) {
            end = Math.max(arr[i], end);
        }

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (helper(arr, mid, max)) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        return st;
    }

    public boolean helper(int arr[], int max, int opr) {
        long op = 0;

        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];

            if (curr > max) {
                op += (curr - 1L) / max;
            }

            if (op > opr) return false;
        }

        return true;
    }
}