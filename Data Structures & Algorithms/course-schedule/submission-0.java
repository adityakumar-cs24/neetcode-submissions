class Solution {
    public boolean canFinish(int numCourses, int[][] pre) {
        int n = numCourses;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        int[] in = new int[n];
        for(int[] edge : pre){
            int u = edge[0];
            int v = edge[1];

            adj.get(v).add(u);
            in[u]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < n; i++){
            if(in[i] == 0){
                q.offer(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            count++;
            for(Integer nbr : adj.get(node)){
                in[nbr]--;
                if(in[nbr] == 0){
                    q.offer(nbr);
                }
            }
        }
        if(count == n) return true;
        return false;
    }
}
