class Solution {
    public int characterReplacement(String s, int k) {
        int arr[]=new int[26];
        int start=0;
        int op=Integer.MIN_VALUE;
         for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            int val=curr-'A';
            arr[val]++;
            int max=Integer.MIN_VALUE;
            for(int j=0;j<26;j++){
               max=Math.max(arr[j],max);
            }
            
            while(max+k<i-start+1){
                int val2=s.charAt(start)-'A';
                arr[val2]--;
                start++;
            }
            op=Math.max(op,i-start+1);
         }
         return op;
    }
}