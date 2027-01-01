class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int low = 0;
        int high=n;
        int res=0;

        while(low<=high) {
            int mid = low+(high-low)/2;
            if(isHindex(citations, mid)) {
                res=mid;
                low = mid+1;
            } else {
                high = mid-1;
            }
        }
        return res;  
    }
    private boolean isHindex(int[] nums, int val) {
        int cnt = 0;
        for(int num : nums) {
            if(num>=val) {
                cnt++;
            }
        }
        return cnt>=val;
    }
}