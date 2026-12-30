class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n+1];

        for(int i=0; i<=n; i++) {
            ans[i] = noOfSetBits(i);
        }
        return ans;
    }

    private int noOfSetBits(int n) {
        int cnt = 0;
        while(n>0) {
            if((n&1)!=0) cnt++;

            n>>=1;
        }
        return cnt;
    }
}