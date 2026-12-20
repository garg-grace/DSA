class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n = nums.length;

        for(int st=0; st<n-1; st++) {
            int max = Integer.max(nums[st],nums[st+1]);
            int min = Integer.min(nums[st],nums[st+1]);
            sum+=(max-min);
            if(st+2>n) break;
            for(int i=st+2; i<n; i++) {
                if(nums[i]>max) max=nums[i];
                if(nums[i]<min) min=nums[i];
                sum+=(max-min);
            }
        }
        return sum;
    }
}