class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        int full = (1<<n)-1;
        Queue<int[]> q = new LinkedList<>();
        boolean[][] seen = new boolean[n][1<<n];
        
        for(int i=0; i<n; i++) {
            q.add(new int[]{i,1<<i});
            seen[i][1<<i] = true;
        }

        int steps=0;
        while(!q.isEmpty()) {
            for(int size = q.size(); size>0; size--) {
                int[] cur = q.poll();
                int node = cur[0];
                int mask = cur[1];
                if(mask == full) return steps;

                for(int next : graph[node]) {
                    int nextMask = mask|(1<<next);
                    if(seen[next][nextMask]) continue;
                    seen[next][nextMask] = true;
                    q.add(new int[]{next, nextMask});
                }
            }
            steps++;
        }
        return -1;
    }
}