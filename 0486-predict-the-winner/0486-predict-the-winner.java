class Solution {
    public boolean predictTheWinner(int[] nums) {
        return helper(1,0,0,nums,0,nums.length-1);
    }
    public boolean helper(int turn,int a,int b,int arr[],int i,int j){
        if(i>j){
            System.out.println(a+"a"+b+"b");
            if(a>=b){
                return true;
            }
            return false;
        }

        if(turn==1){
           int c=a+arr[i];
           boolean v=helper(0,c,b,arr,i+1,j);
           int d=a+arr[j];
           boolean u=helper(0,d,b,arr,i,j-1);
           return u||v;
        }else{
           int c=b+arr[i];
           boolean u=helper(1,a,c,arr,i+1,j);
           int d=b+arr[j];
           boolean v=helper(1,a,d,arr,i,j-1);
           return u&&v;
        }
    }
}