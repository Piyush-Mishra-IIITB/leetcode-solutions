class Solution {
    public int[] prevPermOpt1(int[] arr) {
        int i=arr.length-1;
        int j=arr.length-2;

        int ind=-1;
        while(j>=0){
            if(arr[j]>arr[i]){
                ind=j;
                break;
            }
            i--;
            j--;
        }
        if(ind==-1){
            return arr;
        }else{
            int targ=arr[ind];
            int val=0;
            int id=-1;
            for(int k=ind+1;k<arr.length;k++){
               if(targ>arr[k]){
                   if(val<arr[k]){
                    val=arr[k];
                    id=k;
                   }
               }
            }
            System.out.println(ind+","+targ+","+val+","+id);
            int temp=arr[ind];
            arr[ind]=val;
            arr[id]=temp;
            return arr;
        }

    }
}