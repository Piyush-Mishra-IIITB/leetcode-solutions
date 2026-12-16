
class Solution {
    public class pair {
        int ind;
        long val;

        public pair(int ind, long val) {
            this.ind = ind;
            this.val = val;
        }
    }

    public long[] mostFrequentIDs(int[] arr, int[] freq) {
        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(b.val, a.val)
        );

        HashMap<Integer, Long> hm = new HashMap<>();
        long[] op = new long[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];

            long updated = hm.getOrDefault(curr, 0L) + freq[i];
            hm.put(curr, updated);

            pq.add(new pair(curr, updated));

            while (!pq.isEmpty() &&
                   pq.peek().val != hm.get(pq.peek().ind)) {
                pq.poll();
            }

            op[i] = pq.peek().val;
        }

        return op;
    }
}
