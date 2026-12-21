class Solution {
    public int maxNumberOfFamilies(int n, int[][] arr) {

        HashMap<Integer, boolean[]> hm = new HashMap<>();

        for (int[] a : arr) {
            hm.putIfAbsent(a[0], new boolean[11]);
            hm.get(a[0])[a[1]] = true;
        }

        int op = 0;

        for (boolean[] seats : hm.values()) {

            boolean left = true;
            boolean middle = true;
            boolean right = true;

            for (int i = 2; i <= 5; i++) {
                if (seats[i]) left = false;
            }

            for (int i = 4; i <= 7; i++) {
                if (seats[i]) middle = false;
            }

            for (int i = 6; i <= 9; i++) {
                if (seats[i]) right = false;
            }

            if (left && right) {
                op += 2;
            } else if (left || middle || right) {
                op++;
            }
        }

        op += (n - hm.size()) * 2;

        return op;
    }
}