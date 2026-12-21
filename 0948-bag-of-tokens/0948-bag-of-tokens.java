class Solution {
    public int bagOfTokensScore(int[] arr, int power) {
        int i=0;
        int j=arr.length-1;
        Arrays.sort(arr);
        int score=0;
        int op=0;
        while(i<=j){
            while(i<arr.length && arr[i]<=power){
                power-=arr[i];
                score++;
                op=Math.max(op,score);
                i++;
            }
            if(j>=i){
                score--;
                if(score<0){
                    return op;
                }
                op=Math.max(op,score);
                power+=arr[j];
                j--;
            }
           
        }
        return op;
    }
}