
class Solution {
    public class pair {
        int node;
        int time;

        public pair(int node, int time) {
            this.node = node;
            this.time = time;
        }
    }

    public int secondMinimum(int n, int[][] arr, int time, int change) {

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < arr.length; i++) {
            int a[] = arr[i];
            adj.get(a[0]).add(a[1]);
            adj.get(a[1]).add(a[0]);
        }

        int dist[] = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        int dist2[] = new int[n + 1];
        Arrays.fill(dist2, Integer.MAX_VALUE);

        dist[1] = 0;

        Queue<pair> qq = new LinkedList<>();
        qq.add(new pair(1, 0));

        while (!qq.isEmpty()) {

            pair curr = qq.poll();

            int t = curr.time;
            int mode = curr.node;

            for (Integer it : adj.get(mode)) {

                if ((t / change) % 2 != 0) {
    int vp = t / change;
    t = (vp + 1) * change;
}

int newtime = t + time;

                if (newtime < dist[it]) {

                    dist2[it] = dist[it];
                    dist[it] = newtime;

                    qq.add(new pair(it, newtime));

                } else if (newtime > dist[it] && newtime < dist2[it]) {

                    dist2[it] = newtime;

                    qq.add(new pair(it, newtime));
                }
            }
        }

        return dist2[n];
    }
}
