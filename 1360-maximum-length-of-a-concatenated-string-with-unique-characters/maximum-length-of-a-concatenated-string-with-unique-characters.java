class Solution {
    public int maxLength(List<String> arr) {
        List<Integer> masks = new ArrayList<>();
        masks.add(0);
        int best = 0;

        for(String word : arr) {
            int w = toMask(word);
            if(w==-1) continue;
            int size = masks.size();
            for(int i=0; i<size; i++) {
                int mask = masks.get(i);
                if((mask&w) != 0) continue;
                int joined = (mask|w);
                masks.add(joined);
                best = Math.max(best, Integer.bitCount(joined));
            }
        }
        return best;
    }

    private int toMask(String word) {
        int mask = 0;
        for(char ch : word.toCharArray()) {
            int m = ch-'a';
            if((mask&(1<<m)) != 0) return -1;
            mask |= (1<<m);
        }
        return mask;
    }
}