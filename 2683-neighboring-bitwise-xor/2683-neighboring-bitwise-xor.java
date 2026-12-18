class Solution {
    public boolean doesValidArrayExist(int[] given) {
        int valid1[]=new int[given.length];
        int valid2[]=new int[given.length];
        valid1[0]=0;
        valid1[0]=1;
        for(int i=0;i<given.length;i++){
            if(i<given.length-1){
                if(given[i]==0){
                    valid1[i+1]=valid1[i];
                    valid2[i+1]=valid2[i];
                }else{
                    valid1[i+1]=valid1[i]==1?0:1;
                    valid2[i+1]=valid2[i]==1?0:1;
                }
            }else{
                int a1=valid1[0]^valid1[valid1.length-1];
                int a2=valid2[0]^valid2[valid2.length-1];
                if(a1==given[i] || a2==given[i]){
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}