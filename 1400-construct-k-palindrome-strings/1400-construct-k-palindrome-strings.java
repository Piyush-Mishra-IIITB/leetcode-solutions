class Solution {
    public boolean canConstruct(String s, int k) {
        if(s.length()<k){
            return false;
        }
        int arr[]=new int[26];
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            arr[curr-'a']++;
        }
        int c=0;
        for(int i=0;i<arr.length;i++){
             if(arr[i]%2!=0){
                c++;
             }
        }
        return c<=k;
    }
}