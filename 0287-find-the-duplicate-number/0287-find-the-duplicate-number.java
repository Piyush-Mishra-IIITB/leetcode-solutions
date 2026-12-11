class Solution {
    public int findDuplicate(int[] arr) {
        Arrays.sort(arr);
        int curr=arr[0];
        for(int i=1;i<arr.length;i++){
            if((curr^arr[i])==0){
                return curr;
            }
            curr=arr[i];
        }
        return -1;
    }
}