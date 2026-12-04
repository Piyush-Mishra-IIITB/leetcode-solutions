class Solution {
    public int[][] construct2DArray(int[] orn, int m, int n) {

        if ((long)m * n != orn.length) {
            return new int[0][0];
        }

        int[][] op = new int[m][n];

        int r = 0, c = 0;

        for (int i = 0; i < orn.length; i++) {
            op[r][c] = orn[i];
            c++;

            if (c == n) {
                c = 0;
                r++;
            }
        }

        return op;
    }
}