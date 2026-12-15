class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxLength = 0;
        int left = 0;
        int maxFrequency = 0;
        int[] charCounts = new int[26];
        for (int right = 0; right < n; right++) {
            char current = s.charAt(right);
            charCounts[current - 'A']++;
            maxFrequency = Math.max(maxFrequency, charCounts[current - 'A']);
            int replacementsNeeded = (right - left + 1) - maxFrequency;
            if (replacementsNeeded > k) {
                charCounts[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
