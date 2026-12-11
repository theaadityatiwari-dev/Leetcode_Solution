class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        // 1. Check if s is already a subsequence of t (at most one replacement -> 0 replacements works)
        if (isSubsequence(s, t)) {
            return true;
        }

        // prefEnd[i]: earliest index in t where s[0..i] finishes matching, or -1 if impossible
        int[] prefEnd = new int[m];
        int j = 0;
        for (int i = 0; i < m; i++) {
            char targetChar = s.charAt(i);
            while (j < n && t.charAt(j) != targetChar) {
                j++;
            }
            if (j < n) {
                prefEnd[i] = j;
                j++;
            } else {
                for (int k = i; k < m; k++) {
                    prefEnd[k] = -1;
                }
                break;
            }
        }

        // suffStart[i]: latest index in t where s[i..m-1] can start matching in order, or n if impossible
        int[] suffStart = new int[m];
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            char targetChar = s.charAt(i);
            while (j >= 0 && t.charAt(j) != targetChar) {
                j--;
            }
            if (j >= 0) {
                suffStart[i] = j;
                j--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suffStart[k] = n;
                }
                break;
            }
        }

        // 2. Try replacing index i in s with any character
        for (int i = 0; i < m; i++) {
            int left = (i == 0) ? -1 : prefEnd[i - 1];
            int right = (i == m - 1) ? n : suffStart[i + 1];

            if ((i == 0 || left != -1) && (i == m - 1 || right != n)) {
                // Need at least one character in t strictly between left and right for s[i]
                if (right - left >= 2) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}