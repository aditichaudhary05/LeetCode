class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int start = 0;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            // Case 1: Odd-length palindrome
            int left = i;
            int right = i;

            while (left >= 0 && right < n &&
                   s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            // Move pointers back to the valid palindrome
            left++;
            right--;

            if (right - left + 1 > maxLength) {
                start = left;
                maxLength = right - left + 1;
            }


            // Case 2: Even-length palindrome
            left = i;
            right = i + 1;

            while (left >= 0 && right < n &&
                   s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            // Move pointers back to the valid palindrome
            left++;
            right--;

            if (right - left + 1 > maxLength) {
                start = left;
                maxLength = right - left + 1;
            }
        }

        return s.substring(start, start + maxLength);
    }
}