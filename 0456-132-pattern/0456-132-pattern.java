
class Solution {
    public boolean find132pattern(int[] arr) {
        if (arr.length < 3) {
            return false;
        }

        int left[] = new int[arr.length];
        left[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            left[i] = Math.min(left[i - 1], arr[i]);
        }

        TreeMap<Integer, Integer> tm = new TreeMap<>();

        for (int i = 1; i < arr.length; i++) {
            tm.put(arr[i], tm.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 1; i < arr.length - 1; i++) {
            int curr = arr[i];

            int val = tm.get(curr);
            tm.remove(curr);

            if (val > 1) {
                tm.put(curr, val - 1);
            }

            int sm = left[i - 1];

            if (sm < curr && !tm.isEmpty()) {
                Integer found = tm.higherKey(sm);

                if (found != null && found < curr) {
                    return true;
                }
            }
        }

        return false;
    }
}
