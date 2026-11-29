class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();
        long num = 0;
        int sign = 1;

        // 1. Skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // 2. Check sign
        if (i < n && s.charAt(i) == '+') {
            sign = 1;
            i++;
        }
        else if (i < n && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }

        // 3. Process digits
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digit = s.charAt(i) - '0';

            // 4. Check overflow
            if (num > Integer.MAX_VALUE / 10 ||
                (num == Integer.MAX_VALUE / 10 &&
                 digit > (sign == 1 ? 7 : 8))) {

                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            // 5. Build the number
            num = num * 10 + digit;

            i++;
        }

        // 6. Apply sign
        return (int) (num * sign);
    }
}