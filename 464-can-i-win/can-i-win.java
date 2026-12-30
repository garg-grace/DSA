class Solution {
    public boolean canIWin(int max, int desired) {
        if(desired<=max) return true;
        if(max*(max+1)/2 < desired) return false;

        return solve(0, desired, max, new Boolean[1<<max]);
    }

    private boolean solve(int mask, int remaining, int max,Boolean[] memo) {
        if(memo[mask]!=null) return memo[mask];

        for(int i=0; i<max; i++) {
            if((mask&(1<<i)) != 0) continue;
            int num = i+1;
            if(remaining<=num || !solve(mask|(1<<i),remaining-num,max,memo)){
                return memo[mask]=true;
            }
        }
        return memo[mask] = false;
    }
}