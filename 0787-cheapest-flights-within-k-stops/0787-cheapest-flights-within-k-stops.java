class Solution {
    public class pair {
        int node;
        int val;
        int k;

        public pair(int node, int val, int k) {
            this.node = node;
            this.val = val;
            this.k = k;
        }
    }

    public class pr {
        int ab;
        int bc;

        public pr(int ab, int bc) {
            this.ab = ab;
            this.bc = bc;
        }
    }

    public int findCheapestPrice(int n, int[][] arr, int src, int dst, int k) {

        int dist[][] = new int[n][k + 2];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        List<List<pr>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < arr.length; i++) {
            int a[] = arr[i];
            adj.get(a[0]).add(new pr(a[1], a[2]));
        }

        PriorityQueue<pair> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        pq.add(new pair(src, 0, 0));
        dist[src][0] = 0;

        int op = Integer.MAX_VALUE;

        while (!pq.isEmpty()) {

            pair p = pq.poll();

            int no = p.node;
            int vl = p.val;
            int st = p.k;

            if (no == dst) {
                op = Math.min(op, vl);
                continue;
            }

            if (st == k + 1) {
                continue;
            }

            if (vl > dist[no][st]) continue;

            for (pr curr : adj.get(no)) {

                int ab = curr.ab;
                int bc = curr.bc;

                if (dist[ab][st + 1] > bc + vl) {

                    dist[ab][st + 1] = bc + vl;

                    pq.add(new pair(ab, bc + vl, st + 1));
                }
            }
        }

        return op == Integer.MAX_VALUE ? -1 : op;
    }
}