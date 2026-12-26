
class Node {
    Node arr[] = new Node[26];
    boolean flag = false;

    boolean contains(char curr) {
        return arr[curr - 'a'] != null;
    }

    void put(char curr) {
        arr[curr - 'a'] = new Node();
    }

    Node next(char curr) {
        return arr[curr - 'a'];
    }
}

class Solution {
    Node root;

    public List<List<String>> suggestedProducts(String[] products, String ss) {
        root = new Node();

        for (String s : products) {
            Node temp = root;

            for (int j = 0; j < s.length(); j++) {
                char curr = s.charAt(j);

                if (!temp.contains(curr)) {
                    temp.put(curr);
                }

                temp = temp.next(curr);
            }

            temp.flag = true;
        }

        Node temp = root;
        List<List<String>> op = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < ss.length(); i++) {
            char curr = ss.charAt(i);
            sb.append(curr);

            if (temp != null && temp.contains(curr)) {
                temp = temp.next(curr);

                List<String> ll = new ArrayList<>();
                helper(temp, ll, new StringBuilder(sb));

                op.add(ll);
            } else {
                temp = null;
                op.add(new ArrayList<>());
            }
        }

        return op;
    }

    public void helper(Node temp, List<String> ll, StringBuilder sb) {
        if (temp.flag) {
            ll.add(sb.toString());
        }

        if (ll.size() == 3) {
            return;
        }

        for (int i = 0; i < 26; i++) {
            char curr = (char) (i + 'a');

            if (temp.contains(curr)) {
                Node next = temp.next(curr);

                helper(next, ll, new StringBuilder(sb).append(curr));

                if (ll.size() == 3) {
                    return;
                }
            }
        }
    }
}
