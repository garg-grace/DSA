class Solution {
    public int secondHighest(String s) {
        int num = -1;
        int second = -1;
        for(char ch : s.toCharArray()) {
            if(ch>='0' && ch<='9') {
                int digit = Character.getNumericValue(ch);
                if(digit>num) {
                    second= num;
                    num = digit;
                } else if (digit<num && digit>second) {
                    second = digit;
                }
            }
        }
        return second;
    }
}