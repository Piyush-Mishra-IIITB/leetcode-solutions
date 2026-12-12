class Solution {
    public int[] asteroidCollision(int[] arr) {
        Stack<Integer>ss=new Stack<>();
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            if(curr>0){
                ss.push(curr);
            }else{
                while(!ss.isEmpty()&& ss.peek()>0 && ss.peek()<Math.abs(curr)){
                      ss.pop();
                }
                if(!ss.isEmpty()&& ss.peek()==Math.abs(curr)){
                    ss.pop();
                }else if(ss.isEmpty()|| ss.peek()<0){
                    ss.push(curr);
                }
                
            }
        }
        int op[]=new int[ss.size()];
        int length=ss.size()-1;
        while(!ss.isEmpty()){
            op[length]=ss.pop();
            length--;
        }
        return op;
    }
}