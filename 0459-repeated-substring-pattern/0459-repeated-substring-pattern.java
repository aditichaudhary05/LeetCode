class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();

        for (int len = 1; len <= n / 2; len++) {

            // Check if the length is divisible
            if (n % len == 0) {

                boolean matches = true;

                // Compare characters with the repeating pattern
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) != s.charAt(i % len)) {
                        matches = false;
                        break;
                    }
                }

                if (matches) {
                    return true;
                }
            }
        }

        return false;
    }
}