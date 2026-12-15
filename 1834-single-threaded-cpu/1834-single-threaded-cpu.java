class Solution {
    public class pair {
        int incoming;
        int processing;
        int index;

        public pair(int incoming, int processing, int index) {
            this.incoming = incoming;
            this.processing = processing;
            this.index = index;
        }
    }

    public int[] getOrder(int[][] tasks) {

        PriorityQueue<pair> qq = new PriorityQueue<>((a, b) ->
            Integer.compare(a.incoming, b.incoming)
        );

        for (int i = 0; i < tasks.length; i++) {
            qq.add(new pair(tasks[i][0], tasks[i][1], i));
        }

        PriorityQueue<pair> pq = new PriorityQueue<>((a, b) -> {
            if (a.processing != b.processing) {
                return Integer.compare(a.processing, b.processing);
            }
            return Integer.compare(a.index, b.index);
        });

        long time = 0;
        int op[] = new int[tasks.length];
        int idx = 0;

        while (!pq.isEmpty() || !qq.isEmpty()) {

            while (!qq.isEmpty() && qq.peek().incoming <= time) {
                pq.add(qq.poll());
            }

            if (!pq.isEmpty()) {
                pair p = pq.poll();
                op[idx++] = p.index;
                time += p.processing;
            } else {
                time = qq.peek().incoming;
            }
        }

        return op;
    }
}