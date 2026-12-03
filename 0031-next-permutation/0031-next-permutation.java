
class Solution {
    public void nextPermutation(int[] arr) {
        int pivot = -1;

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) {
                pivot = i;
                break;
            }
        }

        if (pivot == -1) {
            int a = 0, b = arr.length - 1;
            while (a < b) {
                int temp = arr[a];
                arr[a] = arr[b];
                arr[b] = temp;
                a++;
                b--;
            }
            return;
        }

        int val = arr[pivot];
        List<Integer> ll = new ArrayList<>();

        for (int i = pivot + 1; i < arr.length; i++) {
            ll.add(arr[i]);
        }

        Collections.sort(ll);

        int in = -1;

        for (int i = 0; i < ll.size(); i++) {
            if (ll.get(i) > val) {
                in = i;
                break;
            }
        }

        int to = ll.remove(in);
        arr[pivot] = to;

        ll.add(val);
        Collections.sort(ll);

        for (int i = pivot + 1; i < arr.length; i++) {
            arr[i] = ll.get(i - pivot - 1);
        }
    }
}
