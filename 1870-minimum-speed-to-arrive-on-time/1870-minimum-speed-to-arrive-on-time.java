class Solution {
    public int minSpeedOnTime(int[] arr, double hour) {
        int st=1;

        int end=10000000;
        int max=end;
        while(st<=end){
             int mid=st+(end-st)/2;
            //  System.out.println(mid+","+helper(arr,mid,hour));
             if(helper(arr,mid,hour)){
                end=mid-1;
             }else{
                st=mid+1;
             }
        }
        return st<=max?st:-1;
    }
    public boolean helper(int arr[],int val,double hr){
      double value=0;
       for(int i=0;i<arr.length;i++){
          if(i!=arr.length-1){
            if(arr[i]%val!=0){
                 value+=arr[i]/val+1;
            }else{
                value+=arr[i]/val;
            }
          }else{
            value+=(double)arr[i]/val;
          }
       }
       return value<=hr;
    }
}