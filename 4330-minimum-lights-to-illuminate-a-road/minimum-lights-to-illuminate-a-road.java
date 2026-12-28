class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i=0; i<n; i++) {
            int v = lights[i];
            if(v>0) {
                diff[Math.max(0,i-v)]++;
                diff[Math.min(n,i+v+1)]--;
            }
        }
        Arrays.parallelPrefix(diff, Integer::sum);
        int ans = 0;
        int idx=0;
        while(idx<n) {
            if(diff[idx]>0){
                idx++;
            } else {
                ans++;
                idx+=3;
            }
        }
        return ans;
    }
}