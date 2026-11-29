class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder ans = new StringBuilder();
        int tempi=0;
        int tempj=0;
        for (int i = 0, j = 0; i < word1.length() && j < word2.length(); i++, j++) {
            ans.append(word1.charAt(i));
            ans.append(word2.charAt(j));
            tempi++;
            tempj++;
        } 
        while (tempi < word1.length()) {
            ans.append(word1.charAt(tempi));
            tempi++;
        }

        while (tempj < word2.length()) {
            ans.append(word2.charAt(tempj));
            tempj++;
        }   
        return ans.toString();   
    }
    
}