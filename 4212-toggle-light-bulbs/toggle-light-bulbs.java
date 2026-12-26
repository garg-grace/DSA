class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for(int bulb : bulbs) {
            freq[bulb]++;
        }

        List<Integer> res = new ArrayList<>();
        for(int i=1; i<=100; i++) {
            if(freq[i]>0 && freq[i]%2!=0) res.add(i);
        }
        
        return res;
    }
}