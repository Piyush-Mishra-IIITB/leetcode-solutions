
class Solution {
    public class pair {
        int dist;
        int val;

        public pair(int dist, int val) {
            this.dist = dist;
            this.val = val;
        }
    }

    public class pairs {
        int curr;
        int dist;

        public pairs(int curr, int dist) {
            this.curr = curr;
            this.dist = dist;
        }
    }

    public int networkDelayTime(int[][] arr, int n, int k) {

        int dist[] = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        List<List<pair>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < arr.length; i++) {
            int a[] = arr[i];
            adj.get(a[0]-1).add(new pair(a[1]-1, a[2]));
        }

        dist[k-1] = 0;

        PriorityQueue<pairs> pq =
            new PriorityQueue<>((a,b) -> a.dist-b.dist);

        pq.add(new pairs(k-1, 0));

        while(!pq.isEmpty()) {

            pairs p = pq.poll();

            int node = p.curr;
            int val = p.dist;

            if(val > dist[node]) continue;

            for(pair it : adj.get(node)) {

                int a = it.dist;
                int b = it.val;

                if(dist[a] > val+b) {
                    dist[a] = val+b;
                    pq.add(new pairs(a, val+b));
                }
            }
        }

        int op = 0;

        for(int i = 0; i < dist.length; i++) {

            if(dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            op = Math.max(op, dist[i]);
        }

        return op;
    }
}
