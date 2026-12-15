class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        int n = s2.length();
        if (k > n) return false;
        int[] s1Count = new int[26];
        int[] windowCount = new int[26];
        for (int i = 0; i < k; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(s1Count, windowCount)) {
            return true;
        }
        for (int right = k; right < n; right++) {
            windowCount[s2.charAt(right) - 'a']++;       
            windowCount[s2.charAt(right - k) - 'a']--;   
            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
        }
        return false;
    }
}
