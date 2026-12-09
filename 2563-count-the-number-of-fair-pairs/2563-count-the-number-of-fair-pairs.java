class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        int arr[] = nums.clone();
        Arrays.sort(arr);

        long op = 0;

        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];

            long first = (long) lower - curr;
            long sec = (long) upper - curr;

            int f = helper(arr, first);
            int s = helper2(arr, sec);

            int start = Math.max(f, i + 1);

            if (start <= s) {
                op += s - start + 1;
            }
        }

        return op;
    }

    public int helper(int arr[], long targ) {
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

    public int helper2(int arr[], long targ) {
        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] == targ) {
                st = mid + 1;
            } else if (arr[mid] > targ) {
                end = mid - 1;
            } else if (arr[mid] < targ) {
                st = mid + 1;
            }
        }

        return end;
    }
}