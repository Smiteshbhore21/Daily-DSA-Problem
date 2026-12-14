
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;

        int[][] copy = new int[m][];

        for (int i = 0; i < m; i++) {
            copy[i] = grid[i].clone();
        }

        int count = countPyramidsHelper(grid);

        reverse(copy);

        count += countPyramidsHelper(copy);

        return count;
    }

    public int countPyramidsHelper(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] != 0 && grid[i - 1][j] != 0) {

                    grid[i][j] = Math.min(
                        grid[i - 1][j - 1],
                        grid[i - 1][j + 1]
                    ) + 1;

                    count += grid[i][j] - 1;
                }
            }
        }

        return count;
    }

    public void reverse(int[][] grid) {
        int m = grid.length;

        for (int i = 0; i < m / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[m - 1 - i];
            grid[m - 1 - i] = temp;
        }
    }
}
