class Solution {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        Queue<Integer> q = new LinkedList<>();
        int[] vis = new int[n];
        vis[start]=1;
        q.add(start);

        while(!q.isEmpty()) {
            int idx = q.poll();
            int num = arr[idx];
            if(num == 0) return true;

            int idx1 = idx+arr[idx];
            if(idx1<n && vis[idx1]==0) {
                vis[idx1]=1;
                q.add(idx1);
            }

            int idx2 = idx-arr[idx];
            if(idx2>=0 && vis[idx2]==0) {
                vis[idx2]=1;
                q.add(idx2);
            }
        }

        return false;
    }
}