class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket to the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Prefer placing bucket on the right to potentially feed the next hamster
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    // Fallback to placing bucket on the left
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    // No empty spot adjacent to this hamster
                    return -1;
                }
            }
        }

        return buckets;
    }
}