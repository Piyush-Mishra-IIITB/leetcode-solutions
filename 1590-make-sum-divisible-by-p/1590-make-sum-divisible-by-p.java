
class Solution {
    public int minSubarray(int[] arr, int p) {
        long sum = 0;

        for (int x : arr) {
            sum += x;
        }

        int find = (int)(sum % p);
        if (find == 0) return 0;

        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0, -1);

        long currSum = 0;
        int op = arr.length;

        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];

            int fn = (int)(currSum % p);
            int tof = (fn - find + p) % p;

            if (hm.containsKey(tof)) {
                op = Math.min(op, i - hm.get(tof));
            }

            hm.put(fn, i);
        }

        return op == arr.length ? -1 : op;
    }
}
