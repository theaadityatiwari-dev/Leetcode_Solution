class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        ans = Math.max(ans, right[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
            ans = Math.max(ans, right[i]);
        }

        for (int i = 0; i < n; i++) {
            int lLen = (i > 0) ? left[i - 1] : 0;
            int rLen = (i + 1 < n) ? right[i + 1] : 0;
            if (i == 0 || i == n - 1 || nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, lLen + 1 + rLen);
            } else {
                ans = Math.max(ans, Math.max(lLen + 1, 1 + rLen));
            }
        }

        return ans;
    }
}