class Solution {
    public int countGoodSubstrings(String s) {
        HashMap<Character,Integer>hm=new HashMap<>();
        if(s.length()<3){
            return 0;
        }
        int low=0;
        int high=2;
        for(int i=low;i<=high;i++){
            char curr=s.charAt(i);
            if(hm.containsKey(curr)){
                hm.put(curr,hm.get(curr)+1);
            }else{
                hm.put(curr,1);
            }
        }
        int count=0;
        if(hm.size()==3){
            count++;
        }
        while(high<s.length()-1){
            int val=hm.get(s.charAt(low));
            hm.remove(s.charAt(low));
            if(val>1){
                hm.put(s.charAt(low),val-1);
            }
            low++;
            high++;
            if(hm.containsKey(s.charAt(high))){
                hm.put(s.charAt(high),hm.get(s.charAt(high))+1);
            }else{
                hm.put(s.charAt(high),1);
            }
            if(hm.size()==3){
                count++;
            }
        }
        return count;
    }
}