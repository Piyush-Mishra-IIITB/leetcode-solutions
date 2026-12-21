class Solution {
    public List<Integer> numOfBurgers(int tom, int chees) {
        List<Integer>ll=new ArrayList<>();
        if((tom-2*(chees))%2!=0){
            return ll;
        }
        int x=(tom-2*(chees))/2;
        int y=chees-x;
        if(x<0 || y<0){
            return ll;
        }
        ll.add(x);
        ll.add(y);
        return ll;
    }
}