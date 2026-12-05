
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        int fixed[] = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            fixed[s1.charAt(i) - 'a']++;
        }

        int var[] = new int[26];
        int start = 0;
        int end = s1.length() - 1;

        for (int i = start; i <= end; i++) {
            var[s2.charAt(i) - 'a']++;
        }

        if (helper(fixed, var)) return true;

        while (end < s2.length() - 1) {
            var[s2.charAt(start) - 'a']--;

            start++;
            end++;

            var[s2.charAt(end) - 'a']++;

            if (helper(fixed, var)) return true;
        }

        return false;
    }

    public boolean helper(int arr[], int nums[]) {
        for (int i = 0; i < 26; i++) {
            if (arr[i] != nums[i]) return false;
        }
        return true;
    }
}
