class Solution {
    public String minWindow(String s, String t) {

        if(s.length() < t.length()) return "";

        int[] freq = new int[128];

        for(int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }

        int left = 0, required = t.length();
        int minLen = Integer.MAX_VALUE, start = 0;

        for(int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if(freq[ch] > 0) {
                required--;
            }

            freq[ch]--;

            while(required == 0) {

                if(right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                freq[leftChar]++;

                if(freq[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}