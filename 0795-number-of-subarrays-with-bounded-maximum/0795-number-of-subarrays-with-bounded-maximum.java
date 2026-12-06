class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        int start = 0, ans = 0;
        int last = -1;

        for (int i = 0; i < nums.length; i++) {

            tm.put(nums[i], tm.getOrDefault(nums[i], 0) + 1);

            if (nums[i] >= left) last = i;

            while (!tm.isEmpty() && tm.lastKey() > right) {
                int x = nums[start++];

                if (tm.get(x) == 1) tm.remove(x);
                else tm.put(x, tm.get(x) - 1);
            }

            if (last >= start) {
                ans += last - start + 1;
            }
        }

        return ans;
    }
}