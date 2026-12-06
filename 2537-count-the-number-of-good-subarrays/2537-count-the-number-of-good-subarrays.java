
class Solution {
    public long countGood(int[] arr, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        long pairs = 0;
        int start = 0;
        long op = 0;

        for (int i = 0; i < arr.length; i++) {

            int curr = arr[i];
            int get = hm.getOrDefault(curr, 0);

            pairs += get;
            hm.put(curr, get + 1);

            while (pairs >= k) {
                int val = arr[start];
                int freq = hm.get(val);

                pairs -= freq - 1;

                if (freq == 1) hm.remove(val);
                else hm.put(val, freq - 1);

                start++;
            }

            op += i - start + 1;
        }

        long n = arr.length;
        long total = n * (n + 1) / 2;

        return total - op;
    }
}
