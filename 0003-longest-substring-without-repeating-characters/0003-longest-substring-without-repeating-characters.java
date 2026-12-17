class Solution {
    public int lengthOfLongestSubstring(String s) {

        int[] lastSeen = new int[128];
        int l = 0;
        int maxLength = 0;

        for (int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);

            l = Math.max(l, lastSeen[ch]);

            maxLength = Math.max(maxLength, r - l + 1);

            lastSeen[ch] = r + 1;
        }

        return maxLength;
    }
}