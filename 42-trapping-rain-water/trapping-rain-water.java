class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] maxSuffix = new int[n];
        int[] maxPrefix = new int[n];


        for(int i=1; i<n-1; i++) {
            maxPrefix[i] = Math.max(maxPrefix[i-1], height[i-1]);
            maxSuffix[n-i-1] = Math.max(maxSuffix[n-i], height[n-i]);
        }
        
        int res = 0;
        for(int i=1; i<n-1; i++) {
            // System.out.println(i+" "+maxSuffix[i]+" "+maxPrefix[i]);
            int wall =Math.min(maxSuffix[i],maxPrefix[i]);
            if(wall>height[i]) res += wall-height[i];
        }
        return res;
    }
}