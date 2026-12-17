class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftLen = new int[n];
        long[] leftDiff = new long[n];
        leftLen[0] = 1;

        for (int i = 1; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            if (leftLen[i - 1] == 1 || leftDiff[i - 1] == diff) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            leftDiff[i] = diff;
        }

        int[] rightLen = new int[n];
        long[] rightDiff = new long[n];
        rightLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            if (rightLen[i + 1] == 1 || rightDiff[i + 1] == diff) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            rightDiff[i] = diff;
        }

        int ans = 1;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, leftLen[i]);
            ans = Math.max(ans, rightLen[i]);

            if (i > 0) {
                ans = Math.max(ans, leftLen[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, rightLen[i + 1] + 1);
            }

            if (i > 0 && i + 1 < n) {
                long span = (long) nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    long d = span / 2;
                    int takeLeft = (leftLen[i - 1] == 1 || leftDiff[i - 1] == d) ? leftLen[i - 1] : 1;
                    int takeRight = (rightLen[i + 1] == 1 || rightDiff[i + 1] == d) ? rightLen[i + 1] : 1;
                    ans = Math.max(ans, takeLeft + 1 + takeRight);
                }
            }
        }

        return ans;
    }
}