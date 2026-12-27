class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int mini = prices[0];
        int maxProfit = 0;

        for(int i=0; i<n; i++) {
            if(mini>prices[i]) mini=prices[i];
            int profit = prices[i]-mini;
            if(profit>maxProfit) maxProfit=profit;
        }

        return maxProfit;
    }
}