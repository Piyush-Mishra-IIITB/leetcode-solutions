class Solution {
    public int firstMissingPositive(int[] arr) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
              hm.put(arr[i],i);
        }
        for(int i=1;i<=100000;i++){
            if(hm.containsKey(i)==false){
                return i;
            }
        }
        return 100001;
    }
}