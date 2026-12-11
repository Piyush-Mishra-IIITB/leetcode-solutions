class Solution {
    public int mySqrt(int x) {
        int st = 0;
        int end = x;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if ((long)mid * mid == x) {
                return mid;
            } else if ((long)mid * mid > x) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return end;
    }
}