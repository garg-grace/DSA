class Solution {
    public String kthDistinct(String[] arr, int k) {
        int cnt=0;
        Map<String,Integer> mp = new HashMap();

        for(String st : arr) {
            mp.put(st, mp.getOrDefault(st,0)+1);
        }

        for(String st : arr){
            if(mp.get(st)==1) {
                cnt++;
                if(cnt==k) return st;
            }
        }
        return "";
    }
}