import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] counts = new int[distinct];
        int idx = 0;
        for (int count : freq) {
            if (count > 0) {
                counts[idx++] = count;
            }
        }

        Arrays.sort(counts);

        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts[i];
        }

        return deletions;
    }
}