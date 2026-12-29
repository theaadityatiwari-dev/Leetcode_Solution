class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        java.util.Arrays.fill(dp, Integer.MIN_VALUE / 4);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            int cur = dp[mask];
            if (cur == Integer.MIN_VALUE / 4) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    int cand = cur + score[v] * pos;
                    if (cand > dp[nextMask]) {
                        dp[nextMask] = cand;
                    }
                }
            }
        }

        return dp[size - 1];
    }
}