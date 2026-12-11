
class Solution {
    public int[] successfulPairs(int[] nums, int[] arr, long success) {
        Arrays.sort(arr);
        int ou[] = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            long curr = nums[i];
            long targ = (success + curr - 1) / curr;

            int find = smaller(arr, targ);
            int op = arr.length - find;
            ou[i] = op;
        }

        return ou;
    }

    public int smaller(int arr[], long targ) {
        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] >= targ) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return st;
    }
}
