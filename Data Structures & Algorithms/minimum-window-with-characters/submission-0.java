class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        int[] targetCounts = new int[128];
        int[] windowCounts = new int[128];
        int uniqueCharactersNeeded = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (targetCounts[c] == 0) {
                uniqueCharactersNeeded++;
            }
            targetCounts[c]++;
        }
        int uniqueCharactersSatisfied = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int startIdx = 0;
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            if (targetCounts[rightChar] > 0) {
                windowCounts[rightChar]++;
                if (windowCounts[rightChar] == targetCounts[rightChar]) {
                    uniqueCharactersSatisfied++;
                }
            }
            while (uniqueCharactersSatisfied == uniqueCharactersNeeded) {
                if ((right - left + 1) < minLen) {
                    minLen = right - left + 1;
                    startIdx = left;
                }
                char leftChar = s.charAt(left);
                if (targetCounts[leftChar] > 0) {
                    if (windowCounts[leftChar] == targetCounts[leftChar]) {
                        uniqueCharactersSatisfied--;
                    }
                    windowCounts[leftChar]--;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(startIdx, startIdx + minLen);
    }
}

