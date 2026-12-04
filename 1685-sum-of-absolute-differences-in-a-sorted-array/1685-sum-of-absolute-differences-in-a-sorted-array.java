class Solution {
    public int[] getSumAbsoluteDifferences(int[] arr) {
        int sum[]=new int[arr.length];
        sum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sum[i]=arr[i]+sum[i-1];
        }
        int ans[]=new int[arr.length];
        for(int i=0;i<sum.length;i++){
            if(i==0){
                ans[i]=sum[sum.length-1]-arr[i]*sum.length;
            }
            else if(i==sum.length-1){
                ans[i]=arr[i]*sum.length-sum[sum.length-1];
            }else{
                int right=sum[sum.length-1]-sum[i];
                int left=sum[i-1];
                ans[i]=((i*arr[i])-left)+(right-(arr[i]*(arr.length-i-1)));
            }
        }
        return ans;
    }
}