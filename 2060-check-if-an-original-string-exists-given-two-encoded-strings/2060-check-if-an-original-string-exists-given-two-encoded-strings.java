 class Solution {

    private String s1, s2;
    private int n, m;

    private byte[][][] dp;

    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {

        this.s1 = s1;
        this.s2 = s2;

        n = s1.length();
        m = s2.length();

        dp = new byte[n + 1][m + 1][2001];

        return solve(0, 0, 0);
    }

    private boolean solve(int i, int j, int diff) {

        // Base case
        if (i == n && j == m) {
            return diff == 0;
        }

        int index = diff + OFFSET;

        // Memoization
        if (dp[i][j][index] != 0) {
            return dp[i][j][index] == 1;
        }

        // Case 1: Process digits from s1
        if (diff <= 0 && i < n &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i;
                 k < n && Character.isDigit(s1.charAt(k));
                 k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(k + 1, j, diff + num)) {

                    dp[i][j][index] = 1;
                    return true;
                }
            }
        }

        // Case 2: Process digits from s2
        if (diff >= 0 && j < m &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j;
                 k < m && Character.isDigit(s2.charAt(k));
                 k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(i, k + 1, diff - num)) {

                    dp[i][j][index] = 1;
                    return true;
                }
            }
        }

        // Case 3: s1 has extra unknown characters
        if (diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            if (solve(i, j + 1, diff - 1)) {

                dp[i][j][index] = 1;
                return true;
            }
        }

        // Case 4: s2 has extra unknown characters
        if (diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            if (solve(i + 1, j, diff + 1)) {

                dp[i][j][index] = 1;
                return true;
            }
        }

        // Case 5: Both strings are aligned
        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (solve(i + 1, j + 1, 0)) {

                dp[i][j][index] = 1;
                return true;
            }
        }

        // No valid possibility found
        dp[i][j][index] = -1;

        return false;
    }
}