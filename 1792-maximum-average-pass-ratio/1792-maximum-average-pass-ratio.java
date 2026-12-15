
import java.util.*;

class Solution {
    public class pair {
        int a;
        int b;
        double c;

        public pair(int a, int b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }
    }

    public double maxAverageRatio(int[][] arr, int k) {

        PriorityQueue<pair> pq = new PriorityQueue<>(
            (p, q) -> Double.compare(q.c, p.c)
        );

        for (int i = 0; i < arr.length; i++) {
            int[] a = arr[i];

            double gain = (double)(a[1] - a[0]) /
                          (a[1] * (a[1] + 1.0));

            pq.add(new pair(a[0], a[1], gain));
        }

        while (k > 0) {
            pair p = pq.poll();

            int pas = p.a;
            int tot = p.b;

            double gain = (double)(tot - pas) /
                          ((tot + 1.0) * (tot + 2.0));

            pq.add(new pair(pas + 1, tot + 1, gain));

            k--;
        }

        double op = 0;

        while (!pq.isEmpty()) {
            pair p = pq.poll();

            op += (double)p.a / p.b;
        }

        return op / arr.length;
    }
}
