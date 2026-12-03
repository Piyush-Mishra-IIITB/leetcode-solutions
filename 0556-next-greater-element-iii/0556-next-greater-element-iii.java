
class Solution {
    public int nextGreaterElement(int n) {
        List<Integer> ll = new ArrayList<>();

        while(n > 0) {
            ll.add(n % 10);
            n /= 10;
        }

        Collections.reverse(ll);

        int value = -1;

        for(int i = ll.size()-2; i >= 0; i--) {
            if(ll.get(i) < ll.get(i+1)) {
                value = i;
                break;
            }
        }

        if(value == -1) return -1;

        int j = ll.size()-1;

        while(ll.get(j) <= ll.get(value)) {
            j--;
        }

        Collections.swap(ll, value, j);

        List<Integer> l = new ArrayList<>();

        for(int i = value+1; i < ll.size(); i++) {
            l.add(ll.get(i));
        }

        Collections.sort(l);

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i <= value; i++) {
            ans.add(ll.get(i));
        }

        ans.addAll(l);

        long op = 0;

        for(int x : ans) {
            op = op * 10 + x;
        }

        return op > Integer.MAX_VALUE ? -1 : (int)op;
    }
}
