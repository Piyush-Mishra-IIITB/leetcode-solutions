class Solution {
    public class pair {
        char curr;
        int val;

        public pair(char curr, int val) {
            this.curr = curr;
            this.val = val;
        }
    }

    public String frequencySort(String s) {
        PriorityQueue<pair> pq = new PriorityQueue<>((a,b) -> b.val-a.val);

        int arr[] = new int[128];

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            arr[c]++;
        }

        for(int i = 0; i < 128; i++) {
            if(arr[i] > 0) {
                pq.add(new pair((char)i, arr[i]));
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()) {
            pair p = pq.poll();

            for(int i = 0; i < p.val; i++) {
                sb.append(p.curr);
            }
        }

        return sb.toString();
    }
}