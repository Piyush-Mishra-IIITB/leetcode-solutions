class Solution {
    public class pair{
        int ind;
        long score;
        public pair(int ind,Long score){
            this.ind=ind;
            this.score=score;
        }
    }
    public List<Integer> topStudents(String[] positive_feedback, String[] negative_feedback, String[] report, int[] student_id, int k) {
        HashSet<String>pos=new HashSet<>();
        for(int i=0;i<positive_feedback.length;i++){
            pos.add(positive_feedback[i]);
        }
        HashSet<String>neg=new HashSet<>();
        for(int i=0;i<negative_feedback.length;i++){
            neg.add(negative_feedback[i]);
        }
        PriorityQueue<pair>pq=new PriorityQueue<>((a,b)->{
            if(a.score!=b.score){
                return Long.compare(b.score,a.score);
            }else{
                return a.ind-b.ind;
            }
        });
        for(int i=0;i<report.length;i++){
            String s=report[i];
            int in=student_id[i];
            long score=0l;
            String arr[]=s.split(" ");
            for(int j=0;j<arr.length;j++){
                String c=arr[j];
                if(pos.contains(c)){
                    score+=3;
                }else if(neg.contains(c)){
                    score-=1;
                }
            }
            pq.add(new pair(in,score));
        }
        List<Integer>l=new ArrayList<>();
        while(!pq.isEmpty()&& k>0){
            k--;
            pair p=pq.poll();
            l.add(p.ind);
        }
        return l;
    }
}