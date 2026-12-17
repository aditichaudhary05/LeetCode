class Solution {

    private boolean isVowel(char ch) {
        switch(ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                return true;
            default:
                return false;
        }
    }

    public int maxVowels(String s, int k) {

        int count = 0;
        int maxCount = 0;

        // Calculate vowels in the first window
        for(int i = 0; i < k; i++) {
            if(isVowel(s.charAt(i))) {
                count++;
            }
        }

        maxCount = count;

        // Slide the window
        for(int i = k; i < s.length(); i++) {

            // Remove outgoing character
            if(isVowel(s.charAt(i-k))) {
                count--;
            }

            // Add incoming character
            if(isVowel(s.charAt(i))) {
                count++;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}