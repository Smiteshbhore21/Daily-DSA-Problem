class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int result = 0;

        char[] hamstersArray = hamsters.toCharArray();

        for (int i = 0; i < n; i++) {
            if (hamstersArray[i] == 'H') {
                if (i - 1 >= 0 && hamstersArray[i - 1] == 'F')
                    continue;
                if (i + 1 < n && hamstersArray[i + 1] == 'F')
                    continue;

                if (i + 1 < n && hamstersArray[i + 1] == '.') {
                    hamstersArray[i + 1] = 'F';
                    result++;
                    continue;
                }
                if (i - 1 >= 0 && hamstersArray[i - 1] == '.') {
                    hamstersArray[i - 1] = 'F';
                    result++;
                    continue;
                }

                return -1;
            }
        }

        return result;
    }
}
