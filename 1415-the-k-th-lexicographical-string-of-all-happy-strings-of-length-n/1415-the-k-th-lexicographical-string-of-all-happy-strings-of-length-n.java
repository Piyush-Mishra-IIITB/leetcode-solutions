
class Solution {
    public String getHappyString(int n, int k) {
        List<String> op = new ArrayList<>();
        char arr[] = {'a', 'b', 'c'};

        helper(op, new StringBuilder(), n, arr);

        PriorityQueue<String> pq = new PriorityQueue<>();

        for (String it : op) {
            pq.add(it);
        }

        if (pq.size() < k) return "";

        while (k > 1) {
            pq.poll();
            k--;
        }

        return pq.peek();
    }

    public void helper(List<String> op, StringBuilder sb, int n, char arr[]) {
        if (sb.length() == n) {
            op.add(sb.toString());
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            char curr = arr[i];

            if (sb.length() == 0 || curr != sb.charAt(sb.length() - 1)) {
                int length = sb.length();

                sb.append(curr);
                helper(op, sb, n, arr);

                sb.setLength(length);
            }
        }
    }
}
