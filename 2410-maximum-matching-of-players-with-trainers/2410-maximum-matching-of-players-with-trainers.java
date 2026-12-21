class Solution {
    public int matchPlayersAndTrainers(int[] arr1, int[] arr2) {
        int i=0;
        int j=0;
        int op=0;
        Arrays.sort(arr2);
        Arrays.sort(arr1);
        while(i<arr1.length && j<arr2.length){
            int curr=arr1[i];
            while(j<arr2.length && arr2[j]<curr){
                j++;
            }
            if(j<arr2.length){
                op++;
            }
            i++;
            j++;
        }
        return op;
    }
}