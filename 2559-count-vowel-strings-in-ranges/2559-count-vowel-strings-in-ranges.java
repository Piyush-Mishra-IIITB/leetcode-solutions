class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int arr[]=new int[words.length];
        for(int i=0;i<words.length;i++){
            String curr=words[i];
            if(helper(curr)){
                arr[i]=1;
            }else{
                arr[i]=0;
            }
        }
        int sum[]=new int[arr.length];
        sum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sum[i]=arr[i]+sum[i-1];
        }
        int op[]=new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int a[]=queries[i];
            int u=a[0];
            int v=a[1];
            if(u==0){
                op[i]=sum[v];
            }else{
                op[i]=sum[v]-sum[u-1];
            }   
        }
        return op;
    }
    public boolean helper(String curr){
        char a=curr.charAt(0);
        char b=curr.charAt(curr.length()-1);
        boolean first=false;
        boolean second=false;
        if(a=='a' || a=='e'|| a=='i' || a=='o' || a=='u'){
              first=true;
        }
        if(b=='a' || b=='e'|| b=='i' || b=='o' || b=='u'){
              second=true;
        }
        return first && second;
    }
}