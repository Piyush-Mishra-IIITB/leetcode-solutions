class Solution {
    public int minimumRefill(int[] arr, int capacityA, int capacityB) {
        int varA=capacityA;
        int varB=capacityB;
        int i=0;
        int j=arr.length-1;
        int count=0;
        while(j>=i){
            if(i==j){
                if(varA>=varB){
                    if(arr[i]>varA){
                     varA=capacityA;
                     count++;
                     }
                }
                else{
                    if(arr[j]>varB){
                     varB=capacityB;
                     count++;
                    }
                }
            }
            else {
                if(arr[i]>varA){
                varA=capacityA;
                count++;
                }
                if(arr[j]>varB){
                varB=capacityB;
                count++;
                }
            varA=varA-arr[i];
            varB=varB-arr[j];
            }
            i++;
            j--;
        }
        return count;
    }
}