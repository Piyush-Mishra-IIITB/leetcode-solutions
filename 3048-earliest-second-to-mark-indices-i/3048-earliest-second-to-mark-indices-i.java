
class Solution {
    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        int st = 1;
        int end = changeIndices.length;
        int ans = -1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (check(nums, changeIndices, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return ans;
    }

    public boolean check(int[] nums, int[] arr, int mid) {
        int n = nums.length;
        int last[] = new int[n];

        Arrays.fill(last, -1);

        // Last occurrence within first mid seconds
        for (int i = 0; i < mid; i++) {
            last[arr[i] - 1] = i;
        }

        // Every index must appear
        for (int i = 0; i < n; i++) {
            if (last[i] == -1) {
                return false;
            }
        }

        int available = 0;

        for (int i = 0; i < mid; i++) {
            int idx = arr[i] - 1;

            if (last[idx] == i) {
                // Reserve this second for marking
                if (available < nums[idx]) {
                    return false;
                }

                available -= nums[idx];
            } else {
                // Use this second for a decrement
                available++;
            }
        }

        return true;
    }
}
