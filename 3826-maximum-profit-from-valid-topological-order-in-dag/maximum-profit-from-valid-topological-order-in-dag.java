class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for(int[] e: edges) {
            need[e[1]] |= (1<<e[0]);
        }

        int[] dp = new int[1<<n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for(int mask=0; mask<(1<<n); mask++) {
            if(dp[mask]<0) continue;
            int pos = Integer.bitCount(mask)+1;
            for(int v=0; v<n; v++) {
                if((mask & (1<<v)) != 0) continue;
                if((mask & need[v]) != need[v]) continue;

                int next = mask | (1<<v);
                dp[next] = Math.max(dp[next], dp[mask]+score[v]*pos);
            }
        }
        return dp[(1<<n)-1];
    }
}