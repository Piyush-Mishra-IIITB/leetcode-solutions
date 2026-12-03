
class Solution {
    public String largestMerge(String s1, String s2) {
        int i = 0, j = 0;
        StringBuilder sb = new StringBuilder();

        while (i < s1.length() && j < s2.length()) {

            if (s1.charAt(i) > s2.charAt(j)) {
                sb.append(s1.charAt(i++));
            }
            else if (s1.charAt(i) < s2.charAt(j)) {
                sb.append(s2.charAt(j++));
            }
            else {
                int var1 = i, var2 = j;

                while (var1 < s1.length() &&
                       var2 < s2.length() &&
                       s1.charAt(var1) == s2.charAt(var2)) {
                    var1++;
                    var2++;
                }

                if (var1 == s1.length() && var2 == s2.length()) {
                    sb.append(s1.charAt(i++));
                }
                else if (var1 == s1.length()) {
                    sb.append(s2.charAt(j++));
                }
                else if (var2 == s2.length()) {
                    sb.append(s1.charAt(i++));
                }
                else if (s1.charAt(var1) > s2.charAt(var2)) {
                    sb.append(s1.charAt(i++));
                }
                else {
                    sb.append(s2.charAt(j++));
                }
            }
        }

        sb.append(s1.substring(i));
        sb.append(s2.substring(j));

        return sb.toString();
    }
}
