class Solution {
    public char shift(char a, char b) {
        int pos = (int) a + (b - '0');
        return (char) pos;
    }

    public String replaceDigits(String s) {
        int n = s.length();
        char[] c = s.toCharArray();
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0)
                continue;
            c[i] = shift(c[i - 1], c[i]);
        }
        String ans = new String(c);
        return ans;
    }
}