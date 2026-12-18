class Solution {
    public int count(String s){
        int c=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                c++;
            }
        }
        return c;
    }
    public int hammingDistance(int x, int y) {
        int a=x^y;
        return count(Integer.toBinaryString(a));
    }
}