class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int mod = 1000000007;

        int arr[] = nums1.clone();
        Arrays.sort(arr);

        int close[] = new int[arr.length];

        for (int i = 0; i < nums2.length; i++) {
            int curr = nums2[i];

            int greater = helper1(arr, curr);
            int smaller = helper2(arr, curr);

            int closest;

            if (greater == arr.length) {
                closest = arr[smaller];
            } else if (smaller == -1) {
                closest = arr[greater];
            } else {
                closest = Math.abs(arr[greater] - curr) >
                          Math.abs(arr[smaller] - curr)
                          ? arr[smaller] : arr[greater];
            }

            close[i] = closest;
        }

        long total = 0;

        for (int i = 0; i < nums1.length; i++) {
            int diff = Math.abs(nums1[i] - nums2[i]);
            total += diff;
        }

        long op = total;

        for (int i = 0; i < nums1.length; i++) {
            long prev = Math.abs((long) nums1[i] - nums2[i]);
            long curr = Math.abs((long) close[i] - nums2[i]);

            long val = total - prev + curr;
            op = Math.min(val, op);
        }

        return (int) (op % mod);
    }

    public int helper1(int arr[], int targ) {
        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] == targ) {
                return mid;
            } else if (arr[mid] > targ) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return st;
    }

    public int helper2(int arr[], int targ) {
        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] == targ) {
                return mid;
            } else if (arr[mid] > targ) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return end;
    }
}