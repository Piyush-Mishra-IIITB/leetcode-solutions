class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            hm.put(s.charAt(i), i);
        }

        int targ = hm.get(s.charAt(0));
        List<Integer> ll = new ArrayList<>();
        int st = 0;

        for(int i = 0; i < s.length(); i++){

            targ = Math.max(targ, hm.get(s.charAt(i)));

            if(i == targ){
                ll.add(targ - st + 1);
                st = i + 1;
            }
        }

        return ll;
    }
}