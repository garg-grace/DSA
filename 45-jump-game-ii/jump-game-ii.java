class Solution {
    public int jump(int[] nums) {
        int jumps=0;
        int low=0, high=0;

        while(high<nums.length-1){
            int temp = 0;
            for(int i=low; i<=high; i++){
                temp= Math.max(temp, i+ nums[i]);
            }
            low = high+1;
            high = temp;
            jumps++;
        }
        return jumps;
    }
}