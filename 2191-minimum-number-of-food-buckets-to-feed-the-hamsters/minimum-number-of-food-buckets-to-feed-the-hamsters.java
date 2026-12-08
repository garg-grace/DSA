class Solution {
    public int minimumBuckets(String hamsters) {
        char[] charArr = hamsters.toCharArray();
        int buckets = 0;

        for(int i=0; i<charArr.length; i++) {
            if(charArr[i]=='H') {
                if(i>0 && charArr[i-1]=='B') {
                    continue;
                } else if(isNextAvailable(charArr,i)) {
                    charArr[i+1]='B';
                    buckets++;
                } else if(isPrevAvailable(charArr,i)) {
                    charArr[i-1]='B';
                    buckets++;
                } else {
                    return -1;
                }
            }
        }
        return buckets;
    }

    private boolean isPrevAvailable(char[] arr, int i){
        int n = arr.length;
        if(i>0 && arr[i-1]=='.') return true;

        return false;
    }

    private boolean isNextAvailable(char[] arr, int i){
        int n = arr.length;
        if(i<n-1 && arr[i+1]=='.') return true;

        return false;
    }
}