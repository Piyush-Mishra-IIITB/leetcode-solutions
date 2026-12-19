class Solution {
    public int totalHammingDistance(int[] arr) {
        int op=0;
        for(int j=0;j<32;j++){
            int ones=0;
            int zero=0;
            int mask=1<<j;
            for(int i=0;i<arr.length;i++){
                if((mask & arr[i]) !=0){
                    ones++;
                }else{
                    zero++;
                }
            }
            op+=ones*zero;
        }
        return op;
    }
}