class Solution {
    public int countArrangement(int n) {
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=i+1;
        }
        HashSet<Integer>hs=new HashSet<>();
        return helper(hs,arr);
    }
    public int helper(HashSet<Integer>hs,int arr[]){
        if(hs.size()==arr.length){
            return 1;
        }
        int pos=hs.size()+1;
        int a=0;
        for(int i=0;i<arr.length;i++){
            if((((pos)%arr[i])==0 || arr[i]%(pos)==0)&& hs.contains(arr[i])==false){
                hs.add(arr[i]);
                a+=helper(hs,arr);
                hs.remove(arr[i]);
            }
        }
        return a;
    }
}