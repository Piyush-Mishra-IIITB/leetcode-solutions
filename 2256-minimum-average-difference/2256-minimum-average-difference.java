class Solution {
    public int minimumAverageDifference(int[] arr) {
        int n=arr.length;
        long prefix[]=new long[n];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        long diff=Long.MAX_VALUE;
        int index=-1;
        for(int i=0;i<n;i++){
            long curr=prefix[i];
            long next=prefix[n-1]-curr;
            long first=curr/(i+1);
            long sec=0;
            if(i!=n-1){
                sec=next/(n-i-1);
            }
            long val=Math.abs(first-sec);
            if(diff>val){
                diff=val;
                index=i;
            }
        }
        return index;
    }
}