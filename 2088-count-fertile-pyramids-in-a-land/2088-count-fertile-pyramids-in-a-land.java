class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m) {
                        int left = (c - 1 >= 0) ? dp[r + 1][c - 1] : 0;
                        int mid = dp[r + 1][c];
                        int right = (c + 1 < n) ? dp[r + 1][c + 1] : 0;
                        dp[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    } else {
                        dp[r][c] = 1;
                    }
                    if (dp[r][c] > 1) {
                        total += dp[r][c] - 1;
                    }
                }
            }
        }

        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0) {
                        int left = (c - 1 >= 0) ? invDp[r - 1][c - 1] : 0;
                        int mid = invDp[r - 1][c];
                        int right = (c + 1 < n) ? invDp[r - 1][c + 1] : 0;
                        invDp[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    } else {
                        invDp[r][c] = 1;
                    }
                    if (invDp[r][c] > 1) {
                        total += invDp[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}