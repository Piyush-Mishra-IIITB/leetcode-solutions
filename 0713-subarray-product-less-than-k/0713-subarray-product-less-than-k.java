class Solution {
    public int numSubarrayProductLessThanK(int[] arr, int k) {
        if(k<=1){
            return 0;
        }
        int n=arr.length;
        int pr=1;
        int tot=0;
        int start=0;
        for(int i=0;i<arr.length;i++){
              pr*=arr[i];
              while(pr>=k){
                   int val=arr[start];
                   pr=pr/val;
                   start++;
              }
            tot+=i-start+1;
        }
        return tot;
    }
}