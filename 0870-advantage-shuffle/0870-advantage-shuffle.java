class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {

        int n = nums1.length;

        Arrays.sort(nums1);

        TreeMap<Integer, Queue<Integer>> map = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            map.putIfAbsent(nums2[i], new LinkedList<>());
            map.get(nums2[i]).add(i);
        }

        int ans[] = new int[n];

        int left = 0;
        int right = n - 1;

        List<Integer> indices = new ArrayList<>(map.keySet());
        Collections.sort(indices, Collections.reverseOrder());

        for (int val : indices) {

            while (!map.get(val).isEmpty()) {

                int idx = map.get(val).poll();

                if (nums1[right] > val) {
                    ans[idx] = nums1[right];
                    right--;
                } else {
                    ans[idx] = nums1[left];
                    left++;
                }
            }
        }

        return ans;
    }
}