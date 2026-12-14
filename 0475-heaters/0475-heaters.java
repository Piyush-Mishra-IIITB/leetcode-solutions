class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);

        int ans = 0;

        for (int house : houses) {
            int a = helper(heaters, house);
            int b = helper2(heaters, house);

            int right = Integer.MAX_VALUE;
            int left = Integer.MAX_VALUE;

            if (a < heaters.length) {
                right = heaters[a] - house;
            }

            if (b >= 0) {
                left = house - heaters[b];
            }

            ans = Math.max(ans, Math.min(left, right));
        }

        return ans;
    }
    public int helper(int arr[], int val) {
        int st = 0, end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] >= val) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return st;
    }
    public int helper2(int arr[], int val) {
        int st = 0, end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (arr[mid] >= val) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return end;
    }
}