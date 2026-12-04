class Solution {
    public int[] productExceptSelf(int[] arr) {
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count++;
            }
        }
        int op[]=new int[arr.length];
        if(count>1){
             for(int i=0;i<arr.length;i++){
               op[i]=0;
             }
             return op;
        }else if(count==1){
           int ind=0;
           for(int i=0;i<arr.length;i++){
              if(arr[i]==0){
                ind=i;
              }
           }
           int val=1;
           for(int i=0;i<arr.length;i++){
              if(i==ind){
                continue;
              }else{
                val=val*arr[i];
              }
           }
           for(int i=0;i<arr.length;i++){
               op[i]=0;
             }
             op[ind]=val;
             return op;
        }else{
            int val=1;
           for(int i=0;i<arr.length;i++){
                val=val*arr[i];
           }
           for(int i=0;i<arr.length;i++){
                op[i]=val/arr[i];
           }
           return op;
        }
    }
}