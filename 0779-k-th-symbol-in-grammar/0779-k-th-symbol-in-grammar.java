class Solution {
    public int kthGrammar(int n, int k) {
        return helper(n, k, 1);
    }

    public int helper(int n, int k, int a) {
        if (n == 1) {
            return a == 1 ? 0 : 1;
        }

        int value = (k + 1) / 2;

        if (k % 2 != 0) {
            return helper(n - 1, value, a);
        } else {
            return helper(n - 1, value, -a);
        }
    }
}