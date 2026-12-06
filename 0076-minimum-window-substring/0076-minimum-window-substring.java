class Solution {
    public String minWindow(String s, String t) {
        int fixed[]=new int[128];
        for(int i=0;i<t.length();i++){
            char curr=t.charAt(i);
            fixed[curr]++;
        }
        int start=0;
        int var[]=new int[128];
        int ms=-1;
        int length=Integer.MAX_VALUE;
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
            var[curr]++;
            while(helper(var,fixed)){
                if(length>i-start+1){
                      ms=start;
                     length=i-start+1;
                }
                  
                  char c=s.charAt(start);
                  var[c]--;
                  start++;
            }
        }
        return ms==-1?"":s.substring(ms,ms+length);
    }
    public boolean helper(int arr[],int nums[]){
        for(int i=0;i<arr.length;i++){
            if(arr[i]<nums[i]){
                return false;
            }
        }
        return true;
    }
}