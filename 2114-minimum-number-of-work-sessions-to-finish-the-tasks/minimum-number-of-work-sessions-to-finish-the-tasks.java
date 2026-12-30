class Solution {
    public int minSessions(int[] tasks, int sessionTime) {
        int n = tasks.length;
        int[] sessions = new int[1<<n];
        int[] last = new int[1<<n]; 
        Arrays.fill(sessions, n);
        sessions[0] = 1;
        int[] time = new int[1<<n];

        for(int mask=0; mask<(1<<n); mask++) {
            for(int i=0;i<n;i++) {
                if((mask&(1<<i)) != 0) continue;
                int nextMask = mask|(1<<i);
                int s = sessions[mask];
                int t = last[mask]+tasks[i];
                if(t>sessionTime) {
                    s += 1;
                    t = tasks[i];
                }
                if(s<sessions[nextMask] || (s==sessions[nextMask] && t<last[nextMask])) {
                    sessions[nextMask] = s;
                    last[nextMask] = t;
                }
            }
        }
        return sessions[(1<<n)-1];
    }
}