class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int n = nums.length;
        int maxXor = 0;
        for(int num : nums) maxXor|=num;
        int cnt = 0;

        for(int mask=0; mask<(1<<n); mask++) {
            int xor = 0;
            for(int i=0; i<n; i++) {
                if((mask&(1<<i)) == 0) continue;

                xor|=nums[i];
            }
            if(xor==maxXor) cnt++;
        }


        return cnt;
    }
}