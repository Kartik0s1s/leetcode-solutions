 
class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int count = 0;

        // Normal pyramids: bottom to top
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                }
                else if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                }
                else {
                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(dp[i + 1][j],
                                 dp[i + 1][j + 1])
                    );
                }

                if (dp[i][j] > 1) {
                    count += dp[i][j] - 1;
                }
            }
        }

        // Inverse pyramids: top to bottom
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                }
                else if (i == 0 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                }
                else {
                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j],
                                 dp[i - 1][j + 1])
                    );
                }

                if (dp[i][j] > 1) {
                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
