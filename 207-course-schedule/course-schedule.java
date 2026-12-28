class Solution {
    public boolean canFinish(int nv, int[][] pre) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for(int i=0;i<nv;i++)
        g.put(i, new ArrayList<>());
        int[] in = new int[nv];
        for(int[] edge : pre){
            int u = edge[0], v=edge[1];
            g.get(u).add(v);
            in[v]++;
        }
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> vis = new HashSet<>();
        for(int i=0;i<nv;i++){
            if(in[i]==0){
                q.add(i);
                vis.add(i);
            }
        }
        int c=0;
        while(!q.isEmpty()){
            int u = q.remove();
            c++;
            for(int v : g.get(u)){
                if(!vis.contains(v)){
                    in[v]--;
                    if(in[v]==0){
                        q.add(v);
                        vis.add(v);
                    }
                }
            }
        }
        if(c==nv)
        return true;
        return false;
    }
}