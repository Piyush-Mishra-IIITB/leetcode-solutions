class Solution {
    public class dsu{
            List<Integer>rank;
            List<Integer>par;
        public dsu(int n){
            rank=new ArrayList<>();
            par=new ArrayList<>();
            for(int i=0;i<n;i++){
                rank.add(0);
                par.add(i);
            }
        }
        int parn(int n){
            if(n!=par.get(n)){
                par.set(n,parn(par.get(n)));
            }
            return par.get(n);
        }
        void merge(int a,int b){
            int pa=parn(a);
            int pb=parn(b);
            if(pa!=pb){
                if(rank.get(pa)>rank.get(pb)){
                    par.set(pb,pa);
                }else if(rank.get(pa)<rank.get(pb)){
                    par.set(pa,pb);
                }else{
                    int an=rank.get(pa);
                    par.set(pb,pa);
                    rank.set(pa,an+1);
                }
            }
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
           dsu ds=new dsu(edges.length+1);
           int op[]=new int[2];
           for(int i=0;i<edges.length;i++){
            int a[]=edges[i];
            int u=a[0];
            int v=a[1];
            if(ds.parn(u)!=ds.parn(v)){
                ds.merge(u,v);
            }else{
                op[0]=u;
                op[1]=v;
            }
           }
           return op;
    }
}