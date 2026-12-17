import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int l = 0;
        int r = 0;
        int maxLength = 0;

        while (r < s.length()) {

            // If duplicate exists, shrink the window
            while (set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }

            // Add the current character
            set.add(s.charAt(r));

            // Update maximum window length
            maxLength = Math.max(maxLength, r - l + 1);

            // Expand the window
            r++;
        }

        return maxLength;
    }
}