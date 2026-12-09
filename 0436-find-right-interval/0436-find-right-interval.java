class Solution {
    public int[] findRightInterval(int[][] arr) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int nums[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
           int a[]=arr[i];
           int u=a[0];
           int v=a[1];
           hm.put(u,i);
           nums[i]=u;
        }
        int op[]=new int[arr.length];
        Arrays.sort(nums);
        for(int i=0;i<arr.length;i++){
           int a[]=arr[i];
           int u=a[0];
           int v=a[1];
           int value=helper(nums,v);
           if(value>=arr.length){
              op[i]=-1;
           }
           else{
             int tos=nums[value];
              op[i]=hm.get(tos);
           }
        }
        return op;
    }
    public int helper(int arr[],int target){
        int st=0;
        int end=arr.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]>target){
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return st;
    }
}