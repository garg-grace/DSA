class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n = nums.length;
        int total = 0;
        for(int num : nums) total+=num;
        if(total%k != 0) return false;
        int side = total/k;
        int[] dp = new int[1<<n];
        Arrays.fill(dp, -1);
        dp[0]=0;

        for(int mask=0; mask<(1<<n); mask++) {
            if(dp[mask]==-1) continue;
            for(int i=0; i<n; i++) {
                if((mask&(1<<i)) != 0) continue;
                if(dp[mask]+nums[i]>side) continue;

                dp[mask|(1<<i)] = (dp[mask]+nums[i])%side;
            }
        }
        return dp[(1<<n)-1]==0;
    }
}