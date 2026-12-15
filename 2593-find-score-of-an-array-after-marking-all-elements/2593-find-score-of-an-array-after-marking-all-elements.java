class Solution {
    class pair {
        int ind, val;

        pair(int ind, int val) {
            this.ind = ind;
            this.val = val;
        }
    }

    public long findScore(int[] arr) {

        PriorityQueue<pair> pq = new PriorityQueue<>((a, b) -> {
            if (a.val != b.val) {
                return Integer.compare(a.val, b.val);
            }
            return Integer.compare(a.ind, b.ind);
        });

        for (int i = 0; i < arr.length; i++) {
            pq.add(new pair(i, arr[i]));
        }

        boolean vis[] = new boolean[arr.length];
        long score = 0;

        while (!pq.isEmpty()) {
            pair p = pq.poll();

            if (vis[p.ind]) continue;

            score += p.val;
            vis[p.ind] = true;

            if (p.ind > 0) {
                vis[p.ind - 1] = true;
            }

            if (p.ind < arr.length - 1) {
                vis[p.ind + 1] = true;
            }
        }

        return score;
    }
}