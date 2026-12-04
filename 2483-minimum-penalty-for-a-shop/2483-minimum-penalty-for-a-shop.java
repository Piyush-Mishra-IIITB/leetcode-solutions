class Solution {
    public int bestClosingTime(String s) {
        int max=0;
        int ind=0;
        int arr[]=new int[s.length()];
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            if(curr=='Y'){
                arr[i]=1;
            }else{
                arr[i]=-1;
            }
        }
        int sum[]=new int[arr.length];
        sum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sum[i]=arr[i]+sum[i-1];
            
        }
        int curr=0;
        for(int i=0;i<sum.length;i++){
            
             curr=sum[i];
             if(curr>max){
                max=curr;
                ind=i;
             }
             System.out.println(max);
        }
        if(s.charAt(ind)=='Y'){
            return ind+1;
        }else{
            return ind;
        }
    }
}