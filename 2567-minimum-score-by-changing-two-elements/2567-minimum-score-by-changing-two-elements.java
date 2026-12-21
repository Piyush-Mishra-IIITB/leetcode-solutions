class Solution {
    public int minimizeSum(int[] arr) {
        Arrays.sort(arr);

        int n = arr.length;

        if(n <= 3) return 0;

        int a = arr[n-1] - arr[2];
        int b = arr[n-2] - arr[1];
        int c = arr[n-3] - arr[0];

        return Math.min(a, Math.min(b, c));
    }
}