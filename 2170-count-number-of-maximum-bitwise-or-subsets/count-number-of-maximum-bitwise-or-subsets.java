class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int n = nums.length;
        int maxOr = 0;
        for(int num : nums) maxOr|=num;
        int cnt = 0;
        int[] dp  = new int[1<<n];

        for(int mask=1; mask<(1<<n); mask++) {
            int restOr = dp[mask&(mask-1)];
            int i = nums[Integer.numberOfTrailingZeros(mask)];
            dp[mask] = (restOr|i);
            if(dp[mask]==maxOr) cnt++;
        }


        return cnt;
    }
}