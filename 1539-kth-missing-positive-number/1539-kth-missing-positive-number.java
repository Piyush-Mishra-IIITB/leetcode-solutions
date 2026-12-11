class Solution {
    public int findKthPositive(int[] arr, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            hm.put(curr,i);
        }
        int i=1;
        while(k>0){
            if(hm.containsKey(i)){
                i++;
            }else{
                k--;
                i++;
            }
        }
        return i-1;
    }
}