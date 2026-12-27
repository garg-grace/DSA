class Solution {
    private int n;
    public int maxProfit(int[] prices) {
        n = prices.length;
        int[][][] dp = new int[n][2][3];
        for(int i=0; i<n; i++){
            for(int j=0; j<2; j++) {
                Arrays.fill(dp[i][j],-1);
            }
        }
        return solve(prices, dp, 0, 1, 0);
    }

    private int solve(int[] prices, int[][][] dp, int idx, int buy, int tran) {
        if(idx>=n || tran>=2) return 0;
        if(dp[idx][buy][tran]!=-1) return dp[idx][buy][tran];

        int profit = 0;
        if(buy==1) {
            profit = Math.max(-prices[idx]+solve(prices, dp, idx+1, 0, tran),
                                solve(prices, dp, idx+1, 1, tran));
        } else {
            profit = Math.max(prices[idx]+solve(prices, dp, idx+1, 1, tran+1),
                                solve(prices, dp, idx+1, 0, tran));
        }
        return dp[idx][buy][tran]=profit;
    }
}