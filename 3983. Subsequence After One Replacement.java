class Solution {
    public boolean canMakeSubsequence(String str, String tStr) {
        int n = str.length();
        int m = tStr.length();

        char[] s = str.toCharArray();
        char[] t = tStr.toCharArray();

        int[] leftFirstFreeIndex = new int[n];
        Arrays.fill(leftFirstFreeIndex, 100001);

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t[j] != s[i]) {
                j++;
            }

            if (j == m)
                break;

            leftFirstFreeIndex[i] = j + 1;
            j++;
        }

        int[] rightFirstFreeIndex = new int[n];
        Arrays.fill(rightFirstFreeIndex, -1);

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t[j] != s[i]) {
                j--;
            }

            if (j < 0)
                break;

            rightFirstFreeIndex[i] = j - 1;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int leftFree = (i - 1 >= 0) ? leftFirstFreeIndex[i - 1] : 0;
            int rightFree = (i + 1 < n) ? rightFirstFreeIndex[i + 1] : m - 1;

            if (leftFree <= rightFree)
                return true;
        }

        return false;

    }
}
