
class Solution {
    public boolean hasAllCodes(String s, int k) {
        if (s.length() - k + 1 < (1 << k)) return false;

        int arr[] = new int[1 << k];

        for (int i = 0; i <= s.length() - k; i++) {
            String sub = s.substring(i, i + k);
            int val = helper(sub);
            arr[val]++;
        }

        for (int i = 0; i < (1 << k); i++) {
            if (arr[i] == 0) return false;
        }

        return true;
    }

    public int helper(String s) {
        int val = 0;

        for (int i = 0; i < s.length(); i++) {
            val = val * 2 + (s.charAt(i) - '0');
        }

        return val;
    }
}
