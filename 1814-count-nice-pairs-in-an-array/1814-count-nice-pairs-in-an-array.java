class Solution {
    public int countNicePairs(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int op = 0;
        int mod = 1000000007;

        for (int curr : arr) {
            int diff = curr - rev(curr);

            op = (int)((op + (long)hm.getOrDefault(diff, 0)) % mod);

            hm.put(diff, hm.getOrDefault(diff, 0) + 1);
        }

        return op;
    }

    public int rev(int n) {
        int val = 0;
        while (n > 0) {
            val = val * 10 + n % 10;
            n /= 10;
        }
        return val;
    }
}