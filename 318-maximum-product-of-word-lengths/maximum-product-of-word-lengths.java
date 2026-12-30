class Solution {
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] masks = new int[n];
        for(int i=0; i<n; i++) {
            masks[i] = toMask(words[i]);
        }

        int res = 0;
        for(int i=0; i<n; i++) {
            for(int j=i+1; j<n; j++) {
                if((masks[i]&masks[j]) != 0) continue;

                res = Math.max(res, words[i].length()*words[j].length());
            }
        }
        return res;
    }

    private int toMask(String word) {
        int mask = 0;
        for(char ch : word.toCharArray()) {
            int w = ch-'a';
            mask |= (1<<w);
        }
        return mask;
    }
}