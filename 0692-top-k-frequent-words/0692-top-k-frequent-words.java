
class Solution {
    public class pair {
        String s;
        int times;

        public pair(String s, int times) {
            this.s = s;
            this.times = times;
        }
    }

    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> hm = new HashMap<>();

        for (String curr : words) {
            hm.put(curr, hm.getOrDefault(curr, 0) + 1);
        }

        PriorityQueue<pair> pq = new PriorityQueue<>((a, b) -> {
            if (a.times != b.times) {
                return b.times - a.times;
            }
            return a.s.compareTo(b.s);
        });

        for (String c : hm.keySet()) {
            pq.add(new pair(c, hm.get(c)));
        }

        List<String> ans = new ArrayList<>();

        while (k > 0) {
            ans.add(pq.poll().s);
            k--;
        }

        return ans;
    }
}
