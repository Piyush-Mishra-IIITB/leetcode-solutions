class Solution {
    public List<Integer> findAnagrams(String s, String p) {
       
        int fixed[]=new int[26];
        for(int i=0;i<p.length();i++){
            char curr=p.charAt(i);
            int val=curr-'a';
            fixed[val]++;
        }
        List<Integer>ll=new ArrayList<>();
        if(p.length()>s.length()){
            return ll;
        }
        int var[]=new int[26];
        int start=0;
        int end=p.length()-1;
        for(int i=start;i<=end;i++){
            char curr=s.charAt(i);
            int val=curr-'a';
            var[val]++;
        }
        
        if(helper(var,fixed)){
            ll.add(start);
        }
        while(end<s.length()-1){
             char pr=s.charAt(start);
             int pl=pr-'a';
             var[pl]--;
             start++;
             end++;
             char n=s.charAt(end);
             int nl=n-'a';
             var[nl]++;
             if(helper(var,fixed)){
              ll.add(start);
          }
        }
        return ll;
    }
    public boolean helper(int arr[],int nums[]){
         for(int i=0;i<arr.length;i++){
            if(arr[i]!=nums[i]){
                return false;
            }
         }
         return true;
    }
}