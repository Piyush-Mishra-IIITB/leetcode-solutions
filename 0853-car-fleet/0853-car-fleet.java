class Solution {
    public int carFleet(int target, int[] arr, int[] speed) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],speed[i]);
        }
        Arrays.sort(arr);
        int dist[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            dist[i]=target-arr[i];
        }
        float time[]=new float[arr.length];
        for(int i=0;i<dist.length;i++){
            int sp=hm.get(arr[i]);
            int d=dist[i];
            time[i]=(float)d/sp;
            System.out.println(time[i]);
        }
        Stack<Float>ss=new Stack<>();
        for(int i=time.length-1;i>=0;i--){
            float curr=time[i];
            if(!ss.isEmpty() && ss.peek()>=curr){
                continue;
            }else{
                ss.push(curr);
            }
        }
        return ss.size();
    }
}