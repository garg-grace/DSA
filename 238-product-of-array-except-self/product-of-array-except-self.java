class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        for(int i=0; i<n; i++) {
            prefix[i] = (i==0? 1: prefix[i-1]*nums[i-1]);
            suffix[n-i-1] = (n-i-1==n-1 ? 1: suffix[n-i]*nums[n-i]);
        }

        int[] res = new int[n];
        for(int i=0; i<n; i++) {
            res[i] = prefix[i]*suffix[i];
        }

        return res;
    }
}