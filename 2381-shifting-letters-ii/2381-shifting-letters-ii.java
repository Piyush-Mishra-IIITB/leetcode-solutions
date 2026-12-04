class Solution {
    public String shiftingLetters(String s, int[][] ss) {
        int n = s.length();
        int[] arr = new int[n];

        for (int[] a : ss) {
            int u = a[0], v = a[1], w = a[2];

            int val = (w == 0) ? -1 : 1;

            arr[u] += val;

            if (v + 1 < n) {
                arr[v + 1] -= val;
            }
        }

        StringBuilder sb = new StringBuilder();
        int shift = 0;

        for (int i = 0; i < n; i++) {
            shift += arr[i];

            int x = (s.charAt(i) - 'a' + shift) % 26;
            if (x < 0) x += 26;

            sb.append((char) ('a' + x));
        }

        return sb.toString();
    }
}