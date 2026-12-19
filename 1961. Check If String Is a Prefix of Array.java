class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder concat = new StringBuilder("");
        int n = s.length();

        int i = 0;

        for (String word : words) {
            int j = 0;
            int m = word.length();

            while (i < n && j < m && word.charAt(j) == s.charAt(i)) {
                i++;
                j++;
            }

            if (j != 0 && j != m)
                return false;

            if (i < n && j < m && word.charAt(j) != s.charAt(i))
                return false;
        }

        if (i != n)
            return false;

        return true;
    }
}
