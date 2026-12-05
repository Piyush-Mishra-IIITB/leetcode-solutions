class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int n = nums.length;
        int ans[] = new int[n - k + 1];
        int freq[] = new int[51];

        int i = 0, j = 0;

        while (j < n) {

            if (nums[j] < 0) {
                freq[-nums[j]]++;
            }

            if (j - i + 1 == k) {

                int count = 0;

                for (int l = 50; l >= 1; l--) {
                    count += freq[l];

                    if (count >= x) {
                        ans[i] = -l;
                        break;
                    }
                }

                if (nums[i] < 0) {
                    freq[-nums[i]]--;
                }

                i++;
            }

            j++;
        }

        return ans;
    }
}