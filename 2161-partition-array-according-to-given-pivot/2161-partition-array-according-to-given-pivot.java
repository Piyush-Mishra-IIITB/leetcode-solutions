
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int arr[] = new int[nums.length];
        int k = 0;

        for (int x : nums) {
            if (x < pivot) arr[k++] = x;
        }

        for (int x : nums) {
            if (x == pivot) arr[k++] = x;
        }

        for (int x : nums) {
            if (x > pivot) arr[k++] = x;
        }

        return arr;
    }
}
