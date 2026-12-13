class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder str = new StringBuilder("");

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (i % 2 == 1) {
                ch = (char) ((int) s.charAt(i-1) + (int) (ch - '0'));

            }
            str.append(ch);
        }

        return str.toString();
    }
}
