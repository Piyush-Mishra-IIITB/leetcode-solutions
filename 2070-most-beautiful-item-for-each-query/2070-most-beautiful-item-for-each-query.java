class Solution {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        Arrays.sort(items,(a,b)->a[0]-b[0]);

        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i=0;i<items.length;i++){
            int u=items[i][0];
            int v=items[i][1];

            if(hm.containsKey(u)){
                int get=hm.get(u);
                int m=Math.max(get,v);
                hm.put(u,m);
            }else{
                hm.put(u,v);
            }
        }

        int max[]=new int[hm.size()];
        int it[]=new int[hm.size()];

        it[0]=items[0][0];
        max[0]=hm.get(items[0][0]);

        int idx=1;

        for(int i=1;i<items.length;i++){
            int u=items[i][0];

            if(u==items[i-1][0]){
                continue;
            }

            it[idx]=u;
            max[idx]=hm.get(u);
            idx++;
        }

        int prmx[]=new int[max.length];
        prmx[0]=max[0];

        for(int i=1;i<max.length;i++){
            prmx[i]=Math.max(prmx[i-1],max[i]);
        }

        int opO[]=new int[queries.length];

        for(int i=0;i<queries.length;i++){
            int curr=queries[i];
            int value=helper(curr,it);

            if(value>=0){
                opO[i]=prmx[value];
            }else{
                opO[i]=0;
            }
        }

        return opO;
    }

    public int helper(int curr,int arr[]){
        int st=0;
        int end=arr.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;

            if(arr[mid]<=curr){
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return end;
    }
}