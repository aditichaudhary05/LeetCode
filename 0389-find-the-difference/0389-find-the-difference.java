class Solution {
    public char findTheDifference(String s, String t) {
        int[] arrs=new int[26];
        int[] arrt=new int[26];

        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            arrs[ch-'a']++;
        }
        for(int i=0; i<t.length(); i++){
            char ch=t.charAt(i);
            arrt[ch-'a']++;
        }
        for(int i=0; i<arrs.length; i++){
            if(arrs[i]<arrt[i]){
                return (char)(i + 'a');
            }
        }
        return ' ';
    }
}