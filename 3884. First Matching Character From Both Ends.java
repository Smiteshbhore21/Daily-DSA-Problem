class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        int result = Integer.MAX_VALUE;

        int i = 0;
        while (i <= (n - i - 1)) {
            if (s.charAt(i) == s.charAt(n - i - 1))
                result = Math.min(result, i);
            i++;
        }

        return result == Integer.MAX_VALUE ? -1 : result;
    }
}
