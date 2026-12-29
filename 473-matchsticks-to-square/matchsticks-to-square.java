class Solution {
    public boolean makesquare(int[] matchsticks) {
        int n = matchsticks.length;
        int total = 0;
        for(int m : matchsticks) total+=m;
        
        if(total%4 != 0) return false;
        int side = total/4;
        int[] dp = new int[1<<n];
        Arrays.fill(dp,-1);
        dp[0] = 0;

        for(int mask=0; mask<(1<<n); mask++) {
            if(dp[mask] == -1) continue;
            for(int i=0; i<n; i++) {
                if((mask&(1<<i)) != 0) continue;
                if(dp[mask]+matchsticks[i]>side) continue;

                dp[mask|(1<<i)] = (dp[mask]+matchsticks[i])%side;
            }
        }
        return dp[(1<<n)-1] != -1;
    }
}