class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int reqLength=n-k;
        int sum=0;
        for(int i=0;i<cardPoints.length;i++){
            sum+=cardPoints[i];
        }
        int min=0;
        for(int i=0;i<reqLength;i++){
            min+=cardPoints[i];
        }
        int start=0;
        int end=reqLength-1;
        int var=min;
        while(end<cardPoints.length-1){
            int val=cardPoints[start];
            var-=val;
            start++;
            end++;
            int val2=cardPoints[end];
            var+=val2;
            min=Math.min(min,var);
          }
           return sum-min;
        }
       
    
}