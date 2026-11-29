class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();
        int num = 0;
        int sign = 1;

        // Skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Check sign
        if (i < n && s.charAt(i) == '+') {
            i++;
        }
        else if (i < n && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }

        // Set the appropriate limit
        int limit = (sign == -1) ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
        int multMin = limit / 10;

        // Convert digits
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digit = s.charAt(i) - '0';

            if (num < multMin) {
                return sign == -1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }

            num *= 10;

            if (num < limit + digit) {
                return sign == -1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }

            num -= digit;
            i++;
        }

        return (sign == -1) ? num : -num;
    }
}