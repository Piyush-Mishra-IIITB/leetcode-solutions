class Solution {
    public boolean search(int[] arr, int targ) {
        int st=0;
        int end=arr.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(arr[mid]==targ){
                return true;
            }
            boolean ok=false;
            while(arr[mid]==arr[st] && mid>st){
                ok=true;
                st++;
            }
            while(arr[mid]==arr[end] && end>mid){
                ok=true;
                end--;
            }
            if(ok){
                continue;
            }

             if(arr[mid]<arr[end]){
                 if(targ>arr[mid] && targ<=arr[end]){
                    st=mid+1;
                 }else{
                    end=mid-1;
                 }
            }else{
                if(targ>=arr[st] && targ<arr[mid]){
                  end=mid-1;
                }else{
                    st=mid+1;
                }
            }
        }
        return false;
    }
}