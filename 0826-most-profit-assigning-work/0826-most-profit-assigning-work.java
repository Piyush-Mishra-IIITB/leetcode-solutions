class Solution {
    public int maxProfitAssignment(int[] diff, int[] profit, int[] worker) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<profit.length;i++){
            int v=diff[i];
            int u=profit[i];
            if(hm.containsKey(v)){
                hm.put(v,Math.max(u,hm.get(v)));
            }else{
                hm.put(v,u);
            }
        }
        Arrays.sort(diff);
        int prof[]=new int[profit.length];
        for(int i=0;i<diff.length;i++){
             prof[i]=hm.get(diff[i]);
        }
        int maxp[]=new int[profit.length];
        maxp[0]=prof[0];
        for(int i=1;i<prof.length;i++){
            maxp[i]=Math.max(maxp[i-1],prof[i]);
        }
        int value=0;
        for(int i=0;i<worker.length;i++){
           int curr=worker[i];
            int p = helper(curr, diff);
           if(p >= 0){
             value += maxp[p];
            }
           }
        return value;
    }
    public int helper(int val,int arr[]){
         int st=0;
         int end=arr.length-1;
         while(st<=end){
            int mid=st+(end-st)/2;
             if(arr[mid]>val){
                end=mid-1;
            }else{
               st=mid+1;
            }
         }
         return end;
    }
}