class Solution {
    public int maxDistance(int[] arr, int m) {
        Arrays.sort(arr);
        int min=1;
        int max=arr[arr.length-1]-arr[0];
        while(min<=max){
            int mid=min+(max-min)/2;
            if(helper(arr,mid,m)){
                min=mid+1;
            }else{
                max=mid-1;
            }
        }
        return max;
    }
    public boolean helper(int arr[],int value,int m){
        int a=arr[0];
        int count=1;
        for(int i=1;i<arr.length;i++){
            int curr=arr[i];
            if(curr-a>=value){
                a=curr;
                count++;
            }
        }
        return count>=m;
    }
}