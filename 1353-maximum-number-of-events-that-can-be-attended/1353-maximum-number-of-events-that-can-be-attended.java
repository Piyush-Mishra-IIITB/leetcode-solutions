
class Solution {
    public class pair {
        int fir;
        int sec;

        public pair(int fir, int sec) {
            this.fir = fir;
            this.sec = sec;
        }
    }

    public int maxEvents(int[][] arr) {
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a, b) -> a.fir - b.fir
        );

        PriorityQueue<pair> pq2 = new PriorityQueue<>(
            (a, b) -> a.sec - b.sec
        );

        for (int i = 0; i < arr.length; i++) {
            pq.add(new pair(arr[i][0], arr[i][1]));
        }

        int day = 1;
        int op = 0;

        while (!pq.isEmpty() || !pq2.isEmpty()) {

            while (!pq.isEmpty() && pq.peek().fir <= day) {
                pq2.add(pq.poll());
            }

            while (!pq2.isEmpty() && pq2.peek().sec < day) {
                pq2.poll();
            }

            if (!pq2.isEmpty()) {
                pq2.poll();
                op++;
            }

            day++;
        }

        return op;
    }
}
