class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        //rotate last k ele
        rotate(nums, 0, n-k-1);
        rotate(nums, n-k, n-1);
        rotate(nums, 0, n-1);
    }

    private void rotate(int[] nums, int st, int end) {
        while(st<end) {
            int temp = nums[st];
            nums[st] = nums[end];
            nums[end] = temp;
            st++;
            end--;
        }
    }
}