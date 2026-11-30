class Solution {
    public char findTheDifference(String s, String t) {
        int[] arrs=new int[26];
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            arrs[ch-'a']++;
        }
        for(int i=0; i<t.length(); i++){
            char ch=t.charAt(i);
            arrs[ch-'a']--;
            if(arrs[ch-'a']<0){
                return ch;
            }
        }
        return ' ';
    }
}