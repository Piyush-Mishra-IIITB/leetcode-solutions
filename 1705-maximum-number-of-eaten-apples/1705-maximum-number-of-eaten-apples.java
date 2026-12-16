
class Solution {
    public class pair {
        int ind;
        int day;

        public pair(int ind, int day) {
            this.ind = ind;
            this.day = day;
        }
    }

    public int eatenApples(int[] arr, int[] days) {
        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a, b) -> a.day - b.day
        );

        int day = 1;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                pq.add(new pair(arr[i], days[i] + day));
            }

            while (!pq.isEmpty() && pq.peek().day <= day) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                pair p = pq.poll();
                count++;

                p.ind--;

                if (p.ind > 0) {
                    pq.add(p);
                }
            }

            day++;
        }

        while (!pq.isEmpty()) {
            while (!pq.isEmpty() && pq.peek().day <= day) {
                pq.poll();
            }

            if (pq.isEmpty()) break;

            pair p = pq.poll();
            count++;

            p.ind--;

            if (p.ind > 0) {
                pq.add(p);
            }

            day++;
        }

        return count;
    }
}
