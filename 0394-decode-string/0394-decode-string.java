
class Solution {
    public String decodeString(String s) {
        Stack<Character> ss = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (curr == ']') {
                StringBuilder sb = new StringBuilder();

                while (!ss.isEmpty() && ss.peek() != '[') {
                    sb.append(ss.pop());
                }

                ss.pop();

                int value = 0;
                int mul = 1;

                while (!ss.isEmpty() && Character.isDigit(ss.peek())) {
                    char cur = ss.pop();
                    int v = cur - '0';
                    value += v * mul;
                    mul *= 10;
                }

                int times = value;

                while (times > 0) {
                    for (int j = sb.length() - 1; j >= 0; j--) {
                        ss.push(sb.charAt(j));
                    }
                    times--;
                }
            } else {
                ss.push(curr);
            }
        }

        StringBuilder op = new StringBuilder();

        while (!ss.isEmpty()) {
            op.append(ss.pop());
        }

        return op.reverse().toString();
    }
}
