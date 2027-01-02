class Solution {
    public int romanToInt(String s) {
        int num = 0;
        int prev = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            int curr = valueOf(s.charAt(i));
            if (curr < prev) {
                num -= curr;
            } else {
                num += curr;
            }
            prev = curr;
        }
        return num;
    }

    private int valueOf(char ch) {
        return switch (ch) {
            case 'M' -> 1000;
            case 'D' -> 500;
            case 'C' -> 100;
            case 'L' -> 50;
            case 'X' -> 10;
            case 'V' -> 5;
            case 'I' -> 1;
            default -> 0;
        };
    }
}