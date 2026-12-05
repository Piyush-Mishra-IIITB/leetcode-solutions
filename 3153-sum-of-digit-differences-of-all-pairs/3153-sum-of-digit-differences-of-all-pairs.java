class Solution {
    public int helper(int n){
        int l=0;
        while(n>0){
            n=n/10;
            l++;
        }
        return l;
    }
    public long sumDigitDifferences(int[] arr) {
        HashMap<Integer,int []>hm=new HashMap<>();
        int first=arr[0];
        int length=helper(first);
        long op=0;
        for(int i=arr.length-1;i>=0;i--){
            int curr=arr[i];
            int len=length;
            while(curr>0){
                int dig=curr%10;
                int kitnhoskta=arr.length-i-1;
                if(hm.containsKey(dig)){
                     int g[]=hm.get(dig);
                     int values=g[len-1];
                     kitnhoskta-=values;
                     g[len-1]++;
                     hm.put(dig,g);
                }else{
                    int ar[]=new int[10];
                    ar[len-1]++;
                    hm.put(dig,ar);
                }
                op+=kitnhoskta;
                curr=curr/10;
                len--;
            }
        }
        return op;
    }
}