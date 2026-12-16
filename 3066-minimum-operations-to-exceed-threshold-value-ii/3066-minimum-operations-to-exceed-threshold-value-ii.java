
class Solution {
    public int minOperations(int[] arr, int k) {
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {
            pq.add((long) arr[i]);
        }

        int c = 0;

        while (pq.size() > 1 && pq.peek() < k) {
            long a = pq.poll();
            long b = pq.poll();

            long cm = Math.min(a, b) * 2 + Math.max(a, b);

            pq.add(cm);
            c++;
        }

        return pq.peek() >= k ? c : -1;
    }
}
