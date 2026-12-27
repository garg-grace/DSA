class Solution {
    private static int n;
    public int maxProfit(int[] prices) {
        n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0; i<n; i++) {
            Arrays.fill(dp[i],-1);
        }
        return solve(prices, dp, 0, 1);
    }

    private int solve(int[] prices, int[][] dp, int idx, int buy) {
        if(idx>=n) return 0;
        
        if(dp[idx][buy]!=-1) return dp[idx][buy];
        int profit=0;
        if(buy==1) {
            profit = Math.max(solve(prices, dp, idx+1, 0) - prices[idx],
                                solve(prices, dp, idx+1, 1));
        } else {
            profit = Math.max(solve(prices, dp, idx+1, 1) + prices[idx],
                                solve(prices, dp, idx+1, 0));
        }

        return dp[idx][buy]=profit;
    }
}