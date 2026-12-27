class Solution {
    public boolean canJump(int[] arr) {
        if(arr.length==1){
            return true;
        }
        int start=0;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i]+i;
            start=Math.max(start,curr);
            if(start<=i && i<arr.length-1){
                return false;
            }
        }
        return start>=arr.length-1;
    }
}