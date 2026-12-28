
class Solution {
    public class pair {
        StringBuilder curr;
        int moves;

        public pair(StringBuilder curr, int moves) {
            this.curr = curr;
            this.moves = moves;
        }
    }

    public int openLock(String[] deadends, String target) {
        HashSet<String> hs = new HashSet<>();
        for (String s : deadends) {
            hs.add(s);
        }
        if (hs.contains("0000")) return -1;
        Queue<pair> qq = new LinkedList<>();
        HashSet<String> vis = new HashSet<>();
        qq.add(new pair(new StringBuilder("0000"), 0));
        vis.add("0000");
        while (!qq.isEmpty()) {
            pair cur = qq.poll();
            String s = cur.curr.toString();
            if (s.equals(target)) {
                return cur.moves;
            }
            for (int i = 0; i < 4; i++) {
                char ch = s.charAt(i);
                char next = (ch == '9') ? '0' : (char)(ch + 1);
                StringBuilder sb1 = new StringBuilder(s);
                sb1.setCharAt(i, next);
                String str1 = sb1.toString();
                if (!hs.contains(str1) && !vis.contains(str1)) {
                    vis.add(str1);
                    qq.add(new pair(sb1, cur.moves + 1));
                }
                char prev = (ch == '0') ? '9' : (char)(ch - 1);
                StringBuilder sb2 = new StringBuilder(s);
                sb2.setCharAt(i, prev);
                String str2 = sb2.toString();
                if (!hs.contains(str2) && !vis.contains(str2)) {
                    vis.add(str2);
                    qq.add(new pair(sb2, cur.moves + 1));
                }
            }
        }

        return -1;
    }
}
