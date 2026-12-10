class Solution {
    public int[] arrayChange(int[] arr, int[][] operations) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
             int curr=arr[i];
             hm.put(curr,i);
        }
        for(int i=0;i<operations.length;i++){
            int a[]=operations[i];
            int u=a[0];
            int v=a[1];
            int get=hm.get(u);
            hm.remove(u);
            hm.put(v,get);
        }
        int op[]=new int[arr.length];
        for(Integer it:hm.keySet()){
            System.out.println(it);
            int ind=hm.get(it);
            op[ind]=it;
        }
        return op;
    }
}