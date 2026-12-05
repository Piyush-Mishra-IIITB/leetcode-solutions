class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int n = nums.length;
        int ans[] = new int[n - k + 1];

        for (int i = 0; i < k; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        ans[0] = map.lastKey();

        for (int i = k; i < n; i++) {
            int remove = nums[i - k];

            map.put(remove, map.get(remove) - 1);

            if (map.get(remove) == 0) {
                map.remove(remove);
            }

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            ans[i - k + 1] = map.lastKey();
        }

        return ans;
    }
}