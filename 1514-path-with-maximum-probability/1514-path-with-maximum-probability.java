
class Solution {
    public class pair {
        int node;
        double val;

        public pair(int node, double val) {
            this.node = node;
            this.val = val;
        }
    }

    public double maxProbability(int n, int[][] arr, double[] suc,
                                 int start, int end) {

        double dist[] = new double[n];
        Arrays.fill(dist, 0.0);

        List<List<pair>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < arr.length; i++) {
            int a[] = arr[i];

            adj.get(a[0]).add(new pair(a[1], suc[i]));
            adj.get(a[1]).add(new pair(a[0], suc[i]));
        }

        PriorityQueue<pair> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b.val, a.val)
        );

        pq.add(new pair(start, 1.0));
        dist[start] = 1.0;

        while (!pq.isEmpty()) {

            pair p = pq.poll();

            int nd = p.node;
            double vl = p.val;

            if (nd == end) return vl;

            if (vl < dist[nd]) continue;

            for (pair no : adj.get(nd)) {

                int np = no.node;
                double nl = no.val;

                if (dist[np] < nl * vl) {

                    dist[np] = nl * vl;
                    pq.add(new pair(np, dist[np]));
                }
            }
        }

        return 0.0;
    }
}
